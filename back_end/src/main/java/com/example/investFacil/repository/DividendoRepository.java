package com.example.investFacil.repository;
import com.example.investFacil.entity.Dividendo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DividendoRepository extends JpaRepository<Dividendo, Long> {
    List<Dividendo> findByCarteiraIdAndAtivoTicker(Long carteiraId, String ticker);

    void deleteByCarteiraId(Long carteiraId);
}