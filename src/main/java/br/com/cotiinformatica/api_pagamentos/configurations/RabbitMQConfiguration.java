package br.com.cotiinformatica.api_pagamentos.configurations;

import org.springframework.amqp.core.Queue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfiguration {

    @Value("${spring.rabbitmq.queue}")
    private String queue;

    @Bean
    Queue getQueue() {
        return new Queue(queue, true);
    }
}
