package com.example.pagamento_service.repository;

import com.example.pagamento_service.domain.PagamentoCriadoEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PagamentoRepository extends JpaRepository<PagamentoCriadoEvent, Long> {
}
