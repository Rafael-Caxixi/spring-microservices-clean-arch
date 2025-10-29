package com.example.pagamento_service.repository;

import com.example.pagamento_service.domain.entities.PagamentoCriadoEventEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PagamentoRepository extends JpaRepository<PagamentoCriadoEventEntity, Long> {
}
