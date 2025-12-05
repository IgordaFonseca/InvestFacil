package com.example.investFacil.repository;

import com.example.investFacil.entity.Carteira;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CarteiraRepository extends JpaRepository<Carteira, Long> {
    List<Carteira> findByUsuarioCpf(String cpf);

}