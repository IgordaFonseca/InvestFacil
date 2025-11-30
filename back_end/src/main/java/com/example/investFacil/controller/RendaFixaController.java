package com.example.investFacil.controller;
import com.example.investFacil.dto.RendaFixaDTO;
import com.example.investFacil.entity.ClasseAtivo;
import com.example.investFacil.entity.RendaFixa;
import com.example.investFacil.repository.ClasseAtivoRepository;
import com.example.investFacil.repository.RendaFixaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/renda-fixa")
@CrossOrigin(origins = "*")
public class RendaFixaController {

    private final RendaFixaRepository rendaFixaRepository;
    private final ClasseAtivoRepository classeAtivoRepository;

    public RendaFixaController(RendaFixaRepository rendaFixaRepository,
                               ClasseAtivoRepository classeAtivoRepository) {
        this.rendaFixaRepository = rendaFixaRepository;
        this.classeAtivoRepository = classeAtivoRepository;
    }

    @GetMapping
    public List<RendaFixa> listar() {
        return rendaFixaRepository.findAll();
    }

    @GetMapping("/{ticker}")
    public ResponseEntity<RendaFixa> buscar(@PathVariable String ticker) {
        return rendaFixaRepository.findById(ticker)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public RendaFixa criar(@RequestBody RendaFixaDTO dto) {

        RendaFixa rf = new RendaFixa();
        rf.setTicker(dto.getTicker());
        rf.setNome(dto.getNome());
        rf.setTaxa(dto.getTaxa());
        rf.setIndexador(dto.getIndexador());

        if (dto.getVencimento() != null) {
            rf.setVencimento(LocalDate.parse(dto.getVencimento()));
        }

        if (dto.getClasseId() != null) {
            ClasseAtivo classe = classeAtivoRepository.findById(dto.getClasseId()).orElse(null);
            rf.setClasseAtivo(classe);
        }

        return rendaFixaRepository.save(rf);
    }

    @PutMapping("/{ticker}")
    public RendaFixa atualizar(@PathVariable String ticker, @RequestBody RendaFixaDTO dto) {

        RendaFixa rf = rendaFixaRepository.findById(ticker).orElse(null);
        if (rf == null) return null;

        rf.setNome(dto.getNome());
        rf.setTaxa(dto.getTaxa());
        rf.setIndexador(dto.getIndexador());

        if (dto.getVencimento() != null) {
            rf.setVencimento(LocalDate.parse(dto.getVencimento()));
        }

        if (dto.getClasseId() != null) {
            rf.setClasseAtivo(classeAtivoRepository.findById(dto.getClasseId()).orElse(null));
        }

        return rendaFixaRepository.save(rf);
    }

    @DeleteMapping("/{ticker}")
    public void deletar(@PathVariable String ticker) {
        rendaFixaRepository.deleteById(ticker);
    }
}