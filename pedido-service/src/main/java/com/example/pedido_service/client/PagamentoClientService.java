package com.example.pedido_service.client;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.UUID;

/**
 * Cliente REST síncrono para buscar detalhes de usuários no ms-autenticacao.
 * Utiliza chave secreta (X-Internal-Secret) para autenticação Service-to-Service.
 */
@Service
public class PagamentoClientService {

    private static final Logger log = LoggerFactory.getLogger(PagamentoClientService.class);

    private final WebClient webClient;
    private final String pagamentoServiceBaseUrl;
    //private final String internalSecret;

    private static final String INTERNAL_SECRET_HEADER = "X-Internal-Secret";

    public PagamentoClientService(WebClient webClient) {
        this.webClient = webClient;
        this.pagamentoServiceBaseUrl = "http://localhost:8080";
        //this.internalSecret = internalSecret;
    }

    /**
     * Busca os detalhes completos do paciente (nome, email, telefone) no ms-autenticacao.
     * @param userId O ID do paciente.
     * @return PacienteDetails.
     //* @throws RecursoNaoEncontradoException se o usuário não for encontrado (404).
     */
    public void buscarPacientePorId(UUID userId) {
        String url = pagamentoServiceBaseUrl + "/" + userId.toString();
        log.info("RPC INICIADO: Buscando Paciente ID {} via GET {}", userId, url);


    }
}