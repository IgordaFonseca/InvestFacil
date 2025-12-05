package com.example.investFacil.repository;
import com.example.investFacil.entity.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {
    List<Transacao> findByCarteiraIdAndAtivoTicker(Long carteiraId, String ticker);

    void deleteByCarteiraId(Long carteiraId);
}
