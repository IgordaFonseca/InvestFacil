package com.example.investFacil.repository;
import com.example.investFacil.entity.Ativo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AtivoRepository extends JpaRepository<Ativo, String> {

}