package com.example.investFacil.controller;
import com.example.investFacil.dto.ClasseAtivoDTO;
import com.example.investFacil.repository.ClasseAtivoRepository;
import com.example.investFacil.entity.ClasseAtivo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/classes")
@CrossOrigin(origins = "*")
public class ClasseAtivoController {

    private final ClasseAtivoRepository classeAtivoRepository;

    public ClasseAtivoController(ClasseAtivoRepository classeAtivoRepository) {
        this.classeAtivoRepository = classeAtivoRepository;
    }

    @GetMapping
    public List<ClasseAtivo> listar() {
        return classeAtivoRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClasseAtivo> buscar(@PathVariable Long id) {
        return classeAtivoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ClasseAtivo criar(@RequestBody ClasseAtivoDTO dto) {
        ClasseAtivo classe = new ClasseAtivo();
        classe.setNome(dto.getNome());
        classe.setDescricao(dto.getDescricao());

        return classeAtivoRepository.save(classe);
    }

    @PutMapping("/{id}")
    public ClasseAtivo atualizar(@PathVariable Long id, @RequestBody ClasseAtivoDTO dto) {
        ClasseAtivo classe = classeAtivoRepository.findById(id).orElse(null);
        if (classe == null) return null;

        classe.setNome(dto.getNome());
        classe.setDescricao(dto.getDescricao());

        return classeAtivoRepository.save(classe);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        classeAtivoRepository.deleteById(id);
    }
}