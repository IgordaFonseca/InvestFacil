package com.example.investFacil.controller;
import com.example.investFacil.dto.PosicaoDTO;
import com.example.investFacil.entity.Ativo;
import com.example.investFacil.entity.Carteira;
import com.example.investFacil.entity.Posicao;
import com.example.investFacil.repository.PosicaoRepository;
import com.example.investFacil.repository.CarteiraRepository;
import com.example.investFacil.repository.AtivoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/posicoes")
@CrossOrigin("*")
public class PosicaoController {

    private final PosicaoRepository posicaoRepository;
    private final CarteiraRepository carteiraRepository;
    private final AtivoRepository ativoRepository;

    public PosicaoController(PosicaoRepository posicaoRepository,
                             CarteiraRepository carteiraRepository,
                             AtivoRepository ativoRepository) {
        this.posicaoRepository = posicaoRepository;
        this.carteiraRepository = carteiraRepository;
        this.ativoRepository = ativoRepository;
    }

    @GetMapping
    public List<Posicao> listar() {
        return posicaoRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Posicao> buscar(@PathVariable Long id) {
        return posicaoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // cria posição vinculando carteira + ativo
    @PostMapping
    public Posicao criar(@RequestBody PosicaoDTO dto) {

        Posicao p = new Posicao();
        p.setQuantidade(dto.getQuantidade());
        p.setPrecoMedio(dto.getPrecoMedio());
        p.setValorTotal(dto.getValorTotal());

        if (dto.getDataAtualizacao() != null) {
            p.setDataAtualizacao(LocalDate.parse(dto.getDataAtualizacao()));
        }

        if (dto.getCarteiraId() != null) {
            Carteira carteira = carteiraRepository.findById(dto.getCarteiraId()).orElse(null);
            p.setCarteira(carteira);
        }

        if (dto.getTicker() != null) {
            Ativo ativo = ativoRepository.findById(dto.getTicker()).orElse(null);
            p.setAtivo(ativo);
        }

        return posicaoRepository.save(p);
    }


    @GetMapping("/carteira/{carteiraId}")
    public List<Posicao> listarPorCarteira(@PathVariable Long carteiraId) {
        return posicaoRepository.findByCarteiraId(carteiraId);
    }

    @PutMapping("/{id}")
    public Posicao atualizar(@PathVariable Long id, @RequestBody PosicaoDTO dto) {

        Posicao p = posicaoRepository.findById(id).orElse(null);
        if (p == null) {
            return null; // em projeto real: lançar 404
        }

        if (dto.getQuantidade() != null) {
            p.setQuantidade(dto.getQuantidade());
        }

        if (dto.getPrecoMedio() != null) {
            p.setPrecoMedio(dto.getPrecoMedio());
        }

        if (dto.getValorTotal() != null) {
            p.setValorTotal(dto.getValorTotal());
        }

        if (dto.getDataAtualizacao() != null) {
            p.setDataAtualizacao(LocalDate.parse(dto.getDataAtualizacao()));
        }

        if (dto.getCarteiraId() != null) {
            Carteira carteira = carteiraRepository.findById(dto.getCarteiraId()).orElse(null);
            p.setCarteira(carteira);
        }

        if (dto.getTicker() != null) {
            Ativo ativo = ativoRepository.findById(dto.getTicker()).orElse(null);
            p.setAtivo(ativo);
        }

        return posicaoRepository.save(p);
    }


    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        posicaoRepository.deleteById(id);
    }
}