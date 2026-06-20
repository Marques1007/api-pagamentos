package br.com.cotiinformatica.api_pagamentos.controllers;

import br.com.cotiinformatica.api_pagamentos.entities.Pagamento;
import br.com.cotiinformatica.api_pagamentos.services.PagamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/pagamentos")
public class PagamentosController {

    @Autowired
    private PagamentoService pagamentoService;

    @GetMapping
    public ResponseEntity<List<Pagamento>> consultarTodos() {
        return ResponseEntity.ok(pagamentoService.consultarTodos());
    }

    @GetMapping("/intervalo")
    public ResponseEntity<List<Pagamento>> consultarPorIntervalo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFim) {

        return ResponseEntity.ok(pagamentoService.consultarPorIntervalo(dataInicio, dataFim));
    }
}
