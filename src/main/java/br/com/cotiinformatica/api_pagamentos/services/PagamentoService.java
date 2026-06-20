package br.com.cotiinformatica.api_pagamentos.services;

import br.com.cotiinformatica.api_pagamentos.dtos.PedidoMessageDto;
import br.com.cotiinformatica.api_pagamentos.entities.Pagamento;
import br.com.cotiinformatica.api_pagamentos.repositories.PagamentoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class PagamentoService {

    private static final BigDecimal LIMITE_APROVACAO_FAKE = BigDecimal.valueOf(10000);

    @Autowired
    private PagamentoRepository pagamentoRepository;

    @Transactional
    public Pagamento processar(PedidoMessageDto pedido) {

        var pagamentoExistente = pagamentoRepository.findByPedidoId(pedido.getId());
        if (pagamentoExistente.isPresent()) {
            return pagamentoExistente.get();
        }

        var status = calcularStatusFake(pedido.getValor());

        var pagamento = new Pagamento();
        pagamento.setPedidoId(pedido.getId());
        pagamento.setPedidoDataHora(pedido.getDataHora());
        pagamento.setDataHoraProcessamento(LocalDateTime.now());
        pagamento.setValor(pedido.getValor());
        pagamento.setCliente(pedido.getCliente());
        pagamento.setDescricao(pedido.getDescricao());
        pagamento.setTipoPagamento(pedido.getTipoPagamento());
        pagamento.setStatus(status);
        pagamento.setCodigoAutorizacao(UUID.randomUUID().toString());
        pagamento.setMensagem(montarMensagem(status));

        return pagamentoRepository.save(pagamento);
    }

    public List<Pagamento> consultarTodos() {
        return pagamentoRepository.findAll();
    }

    public List<Pagamento> consultarPorIntervalo(LocalDateTime inicio, LocalDateTime fim) {
        return pagamentoRepository.findAllByDataHoraProcessamentoBetween(inicio, fim);
    }

    private String calcularStatusFake(BigDecimal valor) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            return "RECUSADO";
        }

        if (valor.compareTo(LIMITE_APROVACAO_FAKE) > 0) {
            return "RECUSADO";
        }

        return "APROVADO";
    }

    private String montarMensagem(String status) {
        if ("APROVADO".equals(status)) {
            return "Pagamento fake aprovado com sucesso.";
        }

        return "Pagamento fake recusado pela regra de validacao.";
    }
}
