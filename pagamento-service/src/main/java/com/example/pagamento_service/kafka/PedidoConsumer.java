package com.example.pagamento_service.kafka;

import com.example.pagamento_service.domain.entities.PagamentoCriadoEventEntity;
import com.example.pagamento_service.repository.PagamentoRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;


@Component
public class PedidoConsumer {

    private static final String TOPIC_PEDIDO_EVENTS = "pedido-criado";
    private final PagamentoRepository pagamentoRepository;

    public PedidoConsumer(PagamentoRepository pagamentoRepository) {
        this.pagamentoRepository = pagamentoRepository;
    }

    @KafkaListener(topics = TOPIC_PEDIDO_EVENTS, groupId = "grupo-pedido", containerFactory = "kafkaListenerContainerFactory")
    @Transactional
    public void consumir(org.example.events.PedidoCriadoEvent event) {
        System.out.println("Evento recebido: " + event);

        PagamentoCriadoEventEntity pagamento = new PagamentoCriadoEventEntity();
        pagamento.setClienteEmail(event.getClienteEmail());
        pagamento.setValorTotal(event.getValorTotal());

        pagamentoRepository.save(pagamento);
        System.out.println("Pagamento salvo: " + pagamento);
    }
}
