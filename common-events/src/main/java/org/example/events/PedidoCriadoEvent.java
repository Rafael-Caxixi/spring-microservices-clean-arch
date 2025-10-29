package org.example.events;

import java.io.Serializable;

public class PedidoCriadoEvent implements Serializable {
    private Long pedidoId;
    private String clienteEmail;
    private Double valorTotal;

    public PedidoCriadoEvent() {
    }

    public PedidoCriadoEvent(Long pedidoId, String clienteEmail, Double valorTotal) {
        this.pedidoId = pedidoId;
        this.clienteEmail = clienteEmail;
        this.valorTotal = valorTotal;
    }

    public Long getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(Long pedidoId) {
        this.pedidoId = pedidoId;
    }

    public String getClienteEmail() {
        return clienteEmail;
    }

    public void setClienteEmail(String clienteEmail) {
        this.clienteEmail = clienteEmail;
    }

    public Double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }
}