package com.example.investFacil.repository;

import com.example.investFacil.entity.Posicao;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface PosicaoRepository extends JpaRepository<Posicao, Long> {
    List<Posicao> findByCarteiraId(Long carteiraId);
    Optional<Posicao> findByCarteiraIdAndAtivoTicker(Long carteiraId, String ticker);
}