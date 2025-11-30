package com.example.investFacil.service;

import com.example.investFacil.dto.DividendoDTO;
import com.example.investFacil.entity.Ativo;
import com.example.investFacil.entity.Carteira;
import com.example.investFacil.entity.Dividendo;
import com.example.investFacil.entity.Posicao;
import com.example.investFacil.repository.AtivoRepository;
import com.example.investFacil.repository.CarteiraRepository;
import com.example.investFacil.repository.DividendoRepository;
import com.example.investFacil.repository.PosicaoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class DividendoService {

    private final DividendoRepository dividendoRepository;
    private final PosicaoRepository posicaoRepository;
    private final CarteiraRepository carteiraRepository;
    private final AtivoRepository ativoRepository;

    public DividendoService(DividendoRepository dividendoRepository,
                            PosicaoRepository posicaoRepository,
                            CarteiraRepository carteiraRepository,
                            AtivoRepository ativoRepository) {
        this.dividendoRepository = dividendoRepository;
        this.posicaoRepository = posicaoRepository;
        this.carteiraRepository = carteiraRepository;
        this.ativoRepository = ativoRepository;
    }

    public List<Dividendo> listarTodos() {
        return dividendoRepository.findAll();
    }

    public Dividendo buscarPorId(Long id) {
        return dividendoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dividendo não encontrado: " + id));
    }

    @Transactional
    public Dividendo registrar(DividendoDTO dto) {
        Carteira carteira = carteiraRepository.findById(dto.getCarteiraId())
                .orElseThrow(() -> new RuntimeException("Carteira não encontrada: " + dto.getCarteiraId()));

        Ativo ativo = ativoRepository.findById(dto.getTicker())
                .orElseThrow(() -> new RuntimeException("Ativo não encontrado: " + dto.getTicker()));

        Dividendo dividendo = new Dividendo();
        dividendo.setCarteira(carteira);
        dividendo.setAtivo(ativo);
        dividendo.setDataCom(LocalDate.parse(dto.getDataCom()));
        dividendo.setDataPagamento(LocalDate.parse(dto.getDataPagamento()));
        dividendo.setValorPago(dto.getValorPago());

        dividendo = dividendoRepository.save(dividendo);

        atualizarRentabilidadePosicao(carteira.getId(), ativo.getTicker());

        return dividendo;
    }

    @Transactional
    public Dividendo atualizar(Long id, DividendoDTO dto) {
        Dividendo dividendo = buscarPorId(id);

        if (dto.getCarteiraId() != null) {
            Carteira carteira = carteiraRepository.findById(dto.getCarteiraId())
                    .orElseThrow(() -> new RuntimeException("Carteira não encontrada: " + dto.getCarteiraId()));
            dividendo.setCarteira(carteira);
        }

        if (dto.getTicker() != null) {
            Ativo ativo = ativoRepository.findById(dto.getTicker())
                    .orElseThrow(() -> new RuntimeException("Ativo não encontrado: " + dto.getTicker()));
            dividendo.setAtivo(ativo);
        }

        if (dto.getDataCom() != null) {
            dividendo.setDataCom(LocalDate.parse(dto.getDataCom()));
        }
        if (dto.getDataPagamento() != null) {
            dividendo.setDataPagamento(LocalDate.parse(dto.getDataPagamento()));
        }
        if (dto.getValorPago() != null) {
            dividendo.setValorPago(dto.getValorPago());
        }

        dividendo = dividendoRepository.save(dividendo);

        Long carteiraId = dividendo.getCarteira().getId();
        String ticker = dividendo.getAtivo().getTicker();
        atualizarRentabilidadePosicao(carteiraId, ticker);

        return dividendo;
    }

    @Transactional
    public void deletar(Long id) {
        Dividendo dividendo = buscarPorId(id);
        Long carteiraId = dividendo.getCarteira().getId();
        String ticker = dividendo.getAtivo().getTicker();

        dividendoRepository.delete(dividendo);

        atualizarRentabilidadePosicao(carteiraId, ticker);
    }

    @Transactional
    public void atualizarRentabilidadePosicao(Long carteiraId, String ticker) {
        Posicao posicao = posicaoRepository.findByCarteiraIdAndAtivoTicker(carteiraId, ticker)
                .orElse(null);
        if (posicao == null) {
            return;
        }

        List<Dividendo> dividendos = dividendoRepository.findByCarteiraIdAndAtivoTicker(carteiraId, ticker);
        double totalDividendos = dividendos.stream()
                .mapToDouble(d -> safeDouble(d.getValorPago()))
                .sum();

        posicao.setTotalDividendos(totalDividendos);

        double quantidade = safeInt(posicao.getQuantidade());
        double precoMedio = safeDouble(posicao.getPrecoMedio());
        double valorTotal = safeDouble(posicao.getValorTotal());
        double custo = precoMedio * quantidade;

        if (custo > 0.0) {
            double rentab = (valorTotal + totalDividendos - custo) / custo;
            posicao.setRentabilidade(rentab);
        } else {
            posicao.setRentabilidade(null);
        }

        posicaoRepository.save(posicao);
    }

    private double safeDouble(Double value) {
        return value == null ? 0.0 : value;
    }

    private double safeInt(Integer value) {
        return value == null ? 0.0 : value;
    }

    @Transactional
    public void recalcularRentabilidadeTodasPosicoes() {
        List<Posicao> posicoes = posicaoRepository.findAll();
        for (Posicao posicao : posicoes) {
            Long carteiraId = posicao.getCarteira().getId();
            String ticker = posicao.getAtivo().getTicker();
            atualizarRentabilidadePosicao(carteiraId, ticker);
        }
    }
}
