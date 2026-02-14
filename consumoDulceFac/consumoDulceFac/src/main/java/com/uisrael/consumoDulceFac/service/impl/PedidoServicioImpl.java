package com.uisrael.consumoDulceFac.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.consumoDulceFac.modelo.dto.request.PedidoRequestDTO;
import com.uisrael.consumoDulceFac.modelo.dto.response.PedidoResponseDTO;
import com.uisrael.consumoDulceFac.service.IPedidoServicio;

@Service
public class PedidoServicioImpl implements IPedidoServicio {

    private final WebClient client;

    public PedidoServicioImpl(WebClient client) {
        this.client = client;
    }

    @Override
    public List<PedidoResponseDTO> listar() {
        return client.get()
                .uri("/pedidos")
                .retrieve()
                .bodyToFlux(PedidoResponseDTO.class)
                .collectList()
                .block();
    }

    @Override
    public void crear(PedidoRequestDTO dto) {
        client.post()
            .uri("/pedidos")
            .bodyValue(dto)
            .retrieve()
            .bodyToMono(String.class)
            .doOnNext(System.out::println)
            .block();
    }


    @Override
    public void eliminar(int id) {
        client.delete()
                .uri("/pedidos/{id}", id)
                .retrieve()
                .toBodilessEntity()
                .block();
    }
}
