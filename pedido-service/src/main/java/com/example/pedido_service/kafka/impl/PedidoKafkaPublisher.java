package com.example.pedido_service.kafka.impl;

import com.example.pedido_service.kafka.PedidoEventPublisher;
import org.example.events.PedidoCriadoEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PedidoKafkaPublisher implements PedidoEventPublisher {

    @Autowired
    private KafkaTemplate<String, PedidoCriadoEvent> kafkaTemplate;

    @Override
    public void publicarPedidoCriado(PedidoCriadoEvent event) {
        kafkaTemplate.send("pedido-criado", event);
    }

}
