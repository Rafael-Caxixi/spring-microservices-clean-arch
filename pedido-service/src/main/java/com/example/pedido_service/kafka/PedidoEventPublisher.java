package com.example.pedido_service.kafka;

import com.example.pedido_service.domain.dto.PedidoCriadoEvent;
import org.springframework.stereotype.Component;

public interface PedidoEventPublisher {

    void publicarPedidoCriado(PedidoCriadoEvent pedidoCriadoEvent);
}
