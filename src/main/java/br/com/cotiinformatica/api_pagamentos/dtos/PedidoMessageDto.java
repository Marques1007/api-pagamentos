package br.com.cotiinformatica.api_pagamentos.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoMessageDto {

    private Integer id;
    private LocalDateTime dataHora;
    private BigDecimal valor;
    private String cliente;
    private String descricao;
    private String tipoPagamento;
}
