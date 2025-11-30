package com.example.investFacil.controller;

import com.example.investFacil.dto.DividendoDTO;
import com.example.investFacil.entity.Dividendo;
import com.example.investFacil.service.DividendoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dividendos")
@CrossOrigin("*")
public class DividendoController {

    private final DividendoService dividendoService;

    public DividendoController(DividendoService dividendoService) {
        this.dividendoService = dividendoService;
    }

    @GetMapping
    public List<Dividendo> listar() {
        return dividendoService.listarTodos();
    }

    @PostMapping
    public Dividendo criar(@RequestBody DividendoDTO dto) {
        return dividendoService.registrar(dto);
    }

    @PutMapping("/{id}")
    public Dividendo atualizar(@PathVariable Long id, @RequestBody DividendoDTO dto) {
        return dividendoService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        dividendoService.deletar(id);
    }
}
