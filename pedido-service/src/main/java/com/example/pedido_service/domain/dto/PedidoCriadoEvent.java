package com.example.pedido_service.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class PedidoCriadoEvent {

    private Long pedidoId;
    private String clienteEmail;
    private Double valorTotal;

    public PedidoCriadoEvent(Long pedidoId, String clienteEmail, Double valorTotal) {
        this.pedidoId = pedidoId;
        this.clienteEmail = clienteEmail;
        this.valorTotal = valorTotal;
    }
}