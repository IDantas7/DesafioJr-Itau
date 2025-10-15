package br.com.itau.desafio_itau_backend.controller;

import br.com.itau.desafio_itau_backend.dto.StatistcResponse;
import br.com.itau.desafio_itau_backend.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.DoubleSummaryStatistics;

@RestController
@RequestMapping("/statistic")
public class StatisticController {

    private final TransactionService transactionService;
    public StatisticController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping
    public ResponseEntity<StatistcResponse> getStatistic(){
        DoubleSummaryStatistics stats = transactionService.getStatistics();
        return ResponseEntity.ok(new StatistcResponse(stats));
    }
}
