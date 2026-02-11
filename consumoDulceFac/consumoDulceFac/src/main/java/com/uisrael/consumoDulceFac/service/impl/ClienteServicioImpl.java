package com.uisrael.consumoDulceFac.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.consumoDulceFac.modelo.dto.request.ClienteRequestDTO;
import com.uisrael.consumoDulceFac.modelo.dto.response.ClienteResponseDTO;
import com.uisrael.consumoDulceFac.service.IClienteServicio;

@Service
public class ClienteServicioImpl implements IClienteServicio {

    private final WebClient client;

    public ClienteServicioImpl(WebClient client) {
        this.client = client;
    }

    @Override
    public List<ClienteResponseDTO> listar() {
        return client.get()
                .uri("/clientes")
                .retrieve()
                .bodyToFlux(ClienteResponseDTO.class)
                .collectList()
                .block();
    }

    @Override
    public void crear(ClienteRequestDTO dto) {
        client.post()
                .uri("/clientes")
                .bodyValue(dto)
                .retrieve()
                .toBodilessEntity()
                .block();
    }

    @Override
    public void eliminar(int id) {
        client.delete()
                .uri("/clientes/{id}", id)
                .retrieve()
                .toBodilessEntity()
                .block();
    }
}
