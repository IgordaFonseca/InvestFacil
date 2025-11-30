package com.example.investFacil.controller;

import com.example.investFacil.dto.TransacaoDTO;
import com.example.investFacil.entity.Transacao;
import com.example.investFacil.service.TransacaoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transacoes")
@CrossOrigin("*")
public class TransacaoController {

    private final TransacaoService transacaoService;

    public TransacaoController(TransacaoService transacaoService) {
        this.transacaoService = transacaoService;
    }

    @GetMapping
    public List<Transacao> listar() {
        return transacaoService.listarTodas();
    }

    @PostMapping
    public Transacao criar(@RequestBody TransacaoDTO dto) {
        return transacaoService.registrar(dto);
    }

    @PutMapping("/{id}")
    public Transacao atualizar(@PathVariable Long id, @RequestBody TransacaoDTO dto) {
        return transacaoService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        transacaoService.deletar(id);
    }
}
