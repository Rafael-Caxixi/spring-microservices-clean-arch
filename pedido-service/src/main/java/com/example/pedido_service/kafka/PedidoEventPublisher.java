package com.example.pedido_service.kafka;

import org.example.events.PedidoCriadoEvent;

public interface PedidoEventPublisher {

    void publicarPedidoCriado(PedidoCriadoEvent pedidoCriadoEvent);
}
