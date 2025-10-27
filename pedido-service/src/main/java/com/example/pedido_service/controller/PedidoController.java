package com.example.pedido_service.controller;

import com.example.pedido_service.domain.dto.PedidoRequestDto;
import com.example.pedido_service.domain.dto.PedidoResponseDto;
import com.example.pedido_service.services.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    public ResponseEntity<PedidoResponseDto> criarPedido(@RequestBody @Valid PedidoRequestDto dto){

        return ResponseEntity.ok(pedidoService.criarPedido(dto));

    }

}
