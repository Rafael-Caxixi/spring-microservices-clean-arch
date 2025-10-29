package com.example.pedido_service.services;

import com.example.pedido_service.domain.dto.PedidoRequestDto;
import com.example.pedido_service.domain.dto.PedidoResponseDto;
import com.example.pedido_service.domain.entities.PedidoEntity;
import com.example.pedido_service.kafka.PedidoEventPublisher;
import com.example.pedido_service.repository.PedidoRepository;
import org.example.events.PedidoCriadoEvent;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final PedidoEventPublisher eventPublisher;

    public PedidoService(PedidoRepository pedidoRepository, PedidoEventPublisher eventPublisher) {
        this.pedidoRepository = pedidoRepository;
        this.eventPublisher = eventPublisher;
    }

    public PedidoResponseDto criarPedido(PedidoRequestDto dto){
        PedidoEntity pedidoEntity = new PedidoEntity(dto.clienteEmail(), dto.valorTotal());

        PedidoEntity pedidoSalvo = pedidoRepository.save(pedidoEntity);

        PedidoCriadoEvent event = new PedidoCriadoEvent(
                pedidoSalvo.getId(),
                pedidoSalvo.getClienteEmail(),
                pedidoSalvo.getValorTotal()
        );
        eventPublisher.publicarPedidoCriado(event);

        return new PedidoResponseDto(pedidoSalvo.getId(), "Pedido feito com sucesso");
    }

}
