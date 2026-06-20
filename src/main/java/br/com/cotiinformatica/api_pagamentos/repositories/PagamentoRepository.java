package br.com.cotiinformatica.api_pagamentos.repositories;

import br.com.cotiinformatica.api_pagamentos.entities.Pagamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface PagamentoRepository extends JpaRepository<Pagamento, Integer> {

    Optional<Pagamento> findByPedidoId(Integer pedidoId);

    List<Pagamento> findAllByDataHoraProcessamentoBetween(LocalDateTime inicio, LocalDateTime fim);
}
