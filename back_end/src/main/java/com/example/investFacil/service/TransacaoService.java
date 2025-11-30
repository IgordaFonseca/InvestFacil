package com.example.investFacil.service;

import com.example.investFacil.dto.TransacaoDTO;
import com.example.investFacil.entity.*;
import com.example.investFacil.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

import java.util.HashSet;
import java.util.Set;

@Service
public class TransacaoService {

    private final TransacaoRepository transacaoRepository;
    private final PosicaoRepository posicaoRepository;
    private final CarteiraRepository carteiraRepository;
    private final AtivoRepository ativoRepository;

    private int safeInt(Integer value) {
        return value == null ? 0 : value;
    }

    private double safeDouble(Double value) {
        return value == null ? 0.0 : value;
    }

    public TransacaoService(TransacaoRepository transacaoRepository,
                            PosicaoRepository posicaoRepository,
                            CarteiraRepository carteiraRepository,
                            AtivoRepository ativoRepository) {
        this.transacaoRepository = transacaoRepository;
        this.posicaoRepository = posicaoRepository;
        this.carteiraRepository = carteiraRepository;
        this.ativoRepository = ativoRepository;
    }

    public List<Transacao> listarTodas() {
        return transacaoRepository.findAll();
    }

    // POST – cria transação e atualiza posição
    @Transactional
    public Transacao registrar(TransacaoDTO dto) {

        Transacao t = new Transacao();

        // tipo (enum)
        if (dto.getTipo() != null) {
            TipoTransacao tipoEnum = TipoTransacao.valueOf(dto.getTipo().toUpperCase());
            t.setTipo(tipoEnum);
        }

        // data
        if (dto.getData() != null) {
            t.setData(LocalDate.parse(dto.getData()));
        }

        int qtd = safeInt(dto.getQuantidade());
        double preco = safeDouble(dto.getPrecoUnitario());
        double taxa = safeDouble(dto.getTaxa());

        t.setQuantidade(qtd);
        t.setPrecoUnitario(preco);
        t.setTaxa(taxa);

        Carteira carteira = carteiraRepository.findById(dto.getCarteiraId()).orElse(null);
        Ativo ativo = ativoRepository.findById(dto.getTicker()).orElse(null);

        t.setCarteira(carteira);
        t.setAtivo(ativo);

        Transacao salva = transacaoRepository.save(t);

        if (carteira != null && ativo != null) {
            recalcularPosicao(carteira, ativo);
        }

        return salva;
    }

    // PUT – atualiza transação e recalcula posição
    @Transactional
    public Transacao atualizar(Long id, TransacaoDTO dto) {
        Transacao original = transacaoRepository.findById(id).orElse(null);
        if (original == null) {
            return null;
        }

        // guardar carteira+ativo antigos para recalcular depois se mudarem
        Carteira carteiraAntiga = original.getCarteira();
        Ativo ativoAntigo = original.getAtivo();

        // atualizar campos
        if (dto.getTipo() != null) {
            TipoTransacao tipoEnum = TipoTransacao.valueOf(dto.getTipo().toUpperCase());
            original.setTipo(tipoEnum);
        }

        if (dto.getData() != null) {
            original.setData(LocalDate.parse(dto.getData()));
        }

        if (dto.getQuantidade() != null) {
            original.setQuantidade(dto.getQuantidade());
        }

        if (dto.getPrecoUnitario() != null) {
            original.setPrecoUnitario(dto.getPrecoUnitario());
        }

        if (dto.getTaxa() != null) {
            original.setTaxa(dto.getTaxa());
        }

        if (dto.getTicker() != null) {
            Ativo novoAtivo = ativoRepository.findById(dto.getTicker()).orElse(null);
            original.setAtivo(novoAtivo);
        }

        if (dto.getCarteiraId() != null) {
            Carteira novaCarteira = carteiraRepository.findById(dto.getCarteiraId()).orElse(null);
            original.setCarteira(novaCarteira);
        }

        Transacao salva = transacaoRepository.save(original);

        // carteira/ativo atualizados
        Carteira carteiraNova = salva.getCarteira();
        Ativo ativoNovo = salva.getAtivo();

        // se mudou de carteira/ativo, recalcula antiga e nova
        if (carteiraAntiga != null && ativoAntigo != null) {
            recalcularPosicao(carteiraAntiga, ativoAntigo);
        }
        if (carteiraNova != null && ativoNovo != null) {
            // evita recalcular duas vezes o mesmo par
            if (carteiraNova != carteiraAntiga || ativoNovo != ativoAntigo) {
                recalcularPosicao(carteiraNova, ativoNovo);
            }
        }

        return salva;
    }

    // DELETE – remove transação e recalcula posição
    @Transactional
    public void deletar(Long id) {
        Transacao t = transacaoRepository.findById(id).orElse(null);
        if (t == null) {
            return;
        }

        Carteira carteira = t.getCarteira();
        Ativo ativo = t.getAtivo();

        transacaoRepository.delete(t);

        if (carteira != null && ativo != null) {
            recalcularPosicao(carteira, ativo);
        }
    }

    /**
     * Recalcula TODAS as posições do sistema com base nas transações já existentes no banco.
     * - Limpa a tabela de posições
     * - Agrupa por (carteira, ativo)
     * - Chama o recalcularPosicao(...) para cada par
     */
    @Transactional
    public void recalcularTodasAsPosicoes() {
        // Remove todas as posições atuais
        posicaoRepository.deleteAll();

        // Busca todas as transações já gravadas
        List<Transacao> todasTransacoes = transacaoRepository.findAll();
        if (todasTransacoes.isEmpty()) {
            return;
        }

        // Usamos um Set para não recalcular várias vezes o mesmo par carteira+ativo
        Set<String> paresProcessados = new HashSet<>();

        for (Transacao t : todasTransacoes) {
            Carteira carteira = t.getCarteira();
            Ativo ativo = t.getAtivo();

            if (carteira == null || ativo == null) {
                continue;
            }

            String chave = carteira.getId() + "#" + ativo.getTicker();
            if (paresProcessados.contains(chave)) {
                continue;
            }

            // Marca como já processado
            paresProcessados.add(chave);

            // Recalcula posição para esse par carteira+ativo
            recalcularPosicao(carteira, ativo);
        }
    }


    // Recalcula a posição do zero com base em TODAS as transações daquela carteira+ativo
    private void recalcularPosicao(Carteira carteira, Ativo ativo) {

        List<Transacao> transacoes = transacaoRepository
                .findByCarteiraIdAndAtivoTicker(carteira.getId(), ativo.getTicker());

        // se não tem mais transação, apaga a posição (se existir)
        if (transacoes.isEmpty()) {
            posicaoRepository.findByCarteiraIdAndAtivoTicker(carteira.getId(), ativo.getTicker())
                    .ifPresent(posicaoRepository::delete);
            return;
        }

        int quantidade = 0;
        double precoMedio = 0.0;

        for (Transacao t : transacoes) {
            int qtdTrans = safeInt(t.getQuantidade());
            double preco = safeDouble(t.getPrecoUnitario());
            double taxa = safeDouble(t.getTaxa());

            if (t.getTipo() == TipoTransacao.COMPRA) {
                int novaQtd = quantidade + qtdTrans;

                double custoAnterior = precoMedio * quantidade;
                double custoCompra = (preco * qtdTrans) + taxa;

                double novoPm = novaQtd > 0 ? (custoAnterior + custoCompra) / novaQtd : 0.0;

                quantidade = novaQtd;
                precoMedio = novoPm;
            } else if (t.getTipo() == TipoTransacao.VENDA) {
                int novaQtd = quantidade - qtdTrans;
                if (novaQtd < 0) novaQtd = 0;
                quantidade = novaQtd;
                // regra simples: preço médio não muda na venda
            }
        }

        double valorTotal = quantidade * precoMedio;

        Posicao posicao = posicaoRepository
                .findByCarteiraIdAndAtivoTicker(carteira.getId(), ativo.getTicker())
                .orElse(new Posicao());

        posicao.setCarteira(carteira);
        posicao.setAtivo(ativo);
        posicao.setQuantidade(quantidade);
        posicao.setPrecoMedio(precoMedio);
        posicao.setValorTotal(valorTotal);
        posicao.setDataAtualizacao(LocalDate.now());

        posicaoRepository.save(posicao);
    }
}
