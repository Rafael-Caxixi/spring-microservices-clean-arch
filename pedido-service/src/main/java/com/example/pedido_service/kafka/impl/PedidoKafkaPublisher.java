package com.example.pedido_service.kafka.impl;

import com.example.pedido_service.domain.dto.PedidoCriadoEvent;
import com.example.pedido_service.kafka.PedidoEventPublisher;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PedidoKafkaPublisher implements PedidoEventPublisher {

    private final KafkaTemplate<String, PedidoCriadoEvent> kafkaTemplate;

    public PedidoKafkaPublisher(KafkaTemplate<String, PedidoCriadoEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void publicarPedidoCriado(PedidoCriadoEvent event) {
        kafkaTemplate.send("pedido-criado", event);
    }

}
