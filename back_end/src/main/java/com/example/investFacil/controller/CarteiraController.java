package com.example.investFacil.controller;
import com.example.investFacil.dto.CarteiraDTO;
import com.example.investFacil.entity.Carteira;
import com.example.investFacil.entity.Usuario;
import com.example.investFacil.repository.UsuarioRepository;
import com.example.investFacil.repository.CarteiraRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.investFacil.service.CarteiraService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/carteiras")
@CrossOrigin(origins = "*")
public class CarteiraController {

    private final CarteiraService carteiraService;
    private final CarteiraRepository carteiraRepository;
    private final UsuarioRepository usuarioRepository;

    public CarteiraController(CarteiraRepository carteiraRepository,
                              UsuarioRepository usuarioRepository, CarteiraService carteiraService) {
        this.carteiraRepository = carteiraRepository;
        this.usuarioRepository = usuarioRepository;
        this.carteiraService = carteiraService;
    }


    @GetMapping
    public List<Carteira> listar() {
        return carteiraRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Carteira> buscar(@PathVariable Long id) {
        return carteiraRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/usuario/{cpf}")
    public ResponseEntity<List<CarteiraDTO>> listarPorUsuario(@PathVariable String cpf) {
        List<CarteiraDTO> carteiras = this.carteiraService.listarPorUsuario(cpf);
        return ResponseEntity.ok(carteiras);
    }

    // cria carteira para um usuário
    @PostMapping("/usuario/{cpf}")
    public ResponseEntity<Carteira> criar(@PathVariable String cpf,
                                          @RequestBody CarteiraDTO dto) {

        Usuario usuario = usuarioRepository.findById(cpf).orElse(null);
        if (usuario == null) {
            return ResponseEntity.notFound().build();
        }

        Carteira carteira = new Carteira();
        carteira.setNome(dto.getNome());

        if (dto.getDataCriacao() != null) {
            carteira.setDataCriacao(LocalDate.parse(dto.getDataCriacao()));
        }

        carteira.setUsuario(usuario);      // 👈 só isso do lado da relação

        Carteira salva = carteiraRepository.save(carteira);  // 👈 salva só a carteira

        return ResponseEntity.ok(salva);
    }

    @PutMapping("/{id}")
    public Carteira atualizar(@PathVariable Long id, @RequestBody CarteiraDTO dto) {
        Carteira c = carteiraRepository.findById(id).orElse(null);
        if (c == null) return null;

        c.setNome(dto.getNome());
        if (dto.getDataCriacao() != null) {
            c.setDataCriacao(LocalDate.parse(dto.getDataCriacao()));
        }

        return carteiraRepository.save(c);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        carteiraService.excluirCarteira(id);
        return ResponseEntity.noContent().build();
    }

}