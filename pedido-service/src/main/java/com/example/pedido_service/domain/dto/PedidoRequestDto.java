package com.example.pedido_service.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PedidoRequestDto(
        @NotBlank
        String clienteEmail,
        @NotNull
        Double valorTotal
) {
}
