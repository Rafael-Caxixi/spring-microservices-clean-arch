package com.example.pagamento_service.kafka;

import com.example.pagamento_service.domain.PagamentoCriadoEvent;
import com.example.pagamento_service.repository.PagamentoRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.transaction.annotation.Transactional;

public class PedidoConsumer {

    private static final String TOPIC_PEDIDO_EVENTS = "pedido-criado";
    private final PagamentoRepository pagamentoRepository;

    public PedidoConsumer(PagamentoRepository pagamentoRepository) {
        this.pagamentoRepository = pagamentoRepository;
    }

    @KafkaListener(topics = TOPIC_PEDIDO_EVENTS, groupId = "grupo-pedido", containerFactory = "kafkaListenerContainerFactory")
    @Transactional
    public void consumir(PagamentoCriadoEvent pagamentoCriadoEvent) {
        System.out.println("Produto recebido: " + pagamentoCriadoEvent);
        pagamentoRepository.save(pagamentoCriadoEvent);
        System.out.println("Produto salvo: " + pagamentoCriadoEvent);
    }
}
