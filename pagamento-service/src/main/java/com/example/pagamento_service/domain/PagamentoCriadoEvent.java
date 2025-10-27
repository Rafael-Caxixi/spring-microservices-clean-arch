package com.example.pagamento_service.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "pagamentos")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PagamentoCriadoEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "cliente_email")
    private String clienteEmail;
    @Column(name = "valor_total")
    private Double valorTotal;

}