package br.com.cotiinformatica.api_pagamentos.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "pagamentos",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_pagamentos_pedido_id", columnNames = "pedido_id")
        }
)
@Data
public class Pagamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "pedido_id", nullable = false)
    private Integer pedidoId;

    @Column(name = "pedido_data_hora", nullable = false)
    private LocalDateTime pedidoDataHora;

    @Column(name = "data_hora_processamento", nullable = false)
    private LocalDateTime dataHoraProcessamento;

    @Column(name = "valor", nullable = false, precision = 10, scale = 2)
    private BigDecimal valor;

    @Column(name = "cliente", nullable = false, length = 100)
    private String cliente;

    @Column(name = "descricao", nullable = false, length = 250)
    private String descricao;

    @Column(name = "tipo_pagamento", nullable = false, length = 50)
    private String tipoPagamento;

    @Column(name = "status", nullable = false, length = 30)
    private String status;

    @Column(name = "codigo_autorizacao", nullable = false, length = 36)
    private String codigoAutorizacao;

    @Column(name = "mensagem", nullable = false, length = 250)
    private String mensagem;
}
