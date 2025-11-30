package com.example.investFacil.controller;
import com.example.investFacil.dto.UsuarioDTO;
import com.example.investFacil.entity.Usuario;
import com.example.investFacil.repository.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;

    public UsuarioController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping
    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    @GetMapping("/{cpf}")
    public ResponseEntity<Usuario> buscar(@PathVariable String cpf) {
        return usuarioRepository.findById(cpf)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Usuario criar(@RequestBody UsuarioDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setCpf(dto.getCpf());
        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setSenha(dto.getSenha());

        return usuarioRepository.save(usuario);
    }

    @PostMapping("/login")
    public ResponseEntity<Usuario> login(@RequestBody UsuarioDTO dto) {
        return usuarioRepository.findById(dto.getCpf())
                .filter(u -> u.getSenha().equals(dto.getSenha()))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(401).build());
    }

    @PutMapping("/{cpf}")
    public Usuario atualizar(@PathVariable String cpf, @RequestBody UsuarioDTO dto) {
        Usuario usuario = usuarioRepository.findById(cpf).orElse(null);
        if (usuario == null) {
            return null;
        }

        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setSenha(dto.getSenha());

        return usuarioRepository.save(usuario);
    }

    @DeleteMapping("/{cpf}")
    public void deletar(@PathVariable String cpf) {
        usuarioRepository.deleteById(cpf);
    }

}

