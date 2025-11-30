package com.example.investFacil.controller;
import com.example.investFacil.dto.RendaVariavelDTO;
import com.example.investFacil.entity.ClasseAtivo;
import com.example.investFacil.entity.RendaVariavel;
import com.example.investFacil.repository.RendaVariavelRepository;
import com.example.investFacil.repository.ClasseAtivoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/renda-variavel")
@CrossOrigin(origins = "*")
public class RendaVariavelController {

    private final RendaVariavelRepository rendaVariavelRepository;
    private final ClasseAtivoRepository classeAtivoRepository;

    public RendaVariavelController(RendaVariavelRepository rendaVariavelRepository,
                                   ClasseAtivoRepository classeAtivoRepository) {
        this.rendaVariavelRepository = rendaVariavelRepository;
        this.classeAtivoRepository = classeAtivoRepository;
    }

    @GetMapping
    public List<RendaVariavel> listar() {
        return rendaVariavelRepository.findAll();
    }

    @GetMapping("/{ticker}")
    public ResponseEntity<RendaVariavel> buscar(@PathVariable String ticker) {
        return rendaVariavelRepository.findById(ticker)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }



    @PostMapping
    public RendaVariavel criar(@RequestBody RendaVariavelDTO dto) {

        RendaVariavel rv = new RendaVariavel();
        rv.setTicker(dto.getTicker());
        rv.setNome(dto.getNome());
        rv.setSetor(dto.getSetor());
        rv.setBolsa(dto.getBolsa());
        rv.setValorAtual(dto.getValorAtual());

        if (dto.getClasseId() != null) {
            ClasseAtivo classe = classeAtivoRepository.findById(dto.getClasseId()).orElse(null);
            rv.setClasseAtivo(classe);
        }

        return rendaVariavelRepository.save(rv);
    }

    @PutMapping("/{ticker}")
    public RendaVariavel atualizar(@PathVariable String ticker,
                                   @RequestBody RendaVariavelDTO dto) {

        RendaVariavel rv = rendaVariavelRepository.findById(ticker).orElse(null);
        if (rv == null) return null;

        rv.setNome(dto.getNome());
        rv.setSetor(dto.getSetor());
        rv.setBolsa(dto.getBolsa());
        rv.setValorAtual(dto.getValorAtual());

        if (dto.getClasseId() != null) {
            rv.setClasseAtivo(classeAtivoRepository.findById(dto.getClasseId()).orElse(null));
        }

        return rendaVariavelRepository.save(rv);
    }

    @DeleteMapping("/{ticker}")
    public void deletar(@PathVariable String ticker) {
        rendaVariavelRepository.deleteById(ticker);
    }
}