package br.com.cotiinformatica.api_pagamentos.components;

import br.com.cotiinformatica.api_pagamentos.dtos.PedidoMessageDto;
import br.com.cotiinformatica.api_pagamentos.services.PagamentoService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class PedidoMessageConsumer {

    @Autowired
    private PagamentoService pagamentoService;

    @Autowired
    private ObjectMapper objectMapper;

    @RabbitListener(queues = "${spring.rabbitmq.queue}")
    public void consume(String message) throws Exception {
        var pedido = objectMapper.readValue(message, PedidoMessageDto.class);
        pagamentoService.processar(pedido);
    }
}
