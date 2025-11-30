package com.example.investFacil.config;

import com.example.investFacil.service.TransacaoService;
import com.example.investFacil.service.DividendoService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class PosicaoInitializer implements CommandLineRunner {

    private final TransacaoService transacaoService;
    private final DividendoService dividendoService;

    public PosicaoInitializer(TransacaoService transacaoService,
                              DividendoService dividendoService) {
        this.transacaoService = transacaoService;
        this.dividendoService = dividendoService;
    }

    @Override
    public void run(String... args) {
        // 1) Recalcula todas as posições com base nas transações
        transacaoService.recalcularTodasAsPosicoes();

        // 2) Recalcula a rentabilidade de todas as posições com base nos dividendos
        dividendoService.recalcularRentabilidadeTodasPosicoes();
    }
}

