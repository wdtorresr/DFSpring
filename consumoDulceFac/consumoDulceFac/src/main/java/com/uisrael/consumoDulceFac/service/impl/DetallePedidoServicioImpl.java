package com.uisrael.consumoDulceFac.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.consumoDulceFac.modelo.dto.request.DetallePedidoRequestDTO;
import com.uisrael.consumoDulceFac.modelo.dto.response.DetallePedidoResponseDTO;
import com.uisrael.consumoDulceFac.service.IDetallePedidoServicio;

@Service
public class DetallePedidoServicioImpl implements IDetallePedidoServicio {

    private final WebClient client;

    public DetallePedidoServicioImpl(WebClient client) {
        this.client = client;
    }

    @Override
    public List<DetallePedidoResponseDTO> listar() {
        return client.get()
                .uri("/detalles-pedido")
                .retrieve()
                .bodyToFlux(DetallePedidoResponseDTO.class)
                .collectList()
                .block();
    }

    @Override
    public void crear(DetallePedidoRequestDTO dto) {
        client.post()
                .uri("/detalles-pedido")
                .bodyValue(dto)
                .retrieve()
                .toBodilessEntity()
                .block();
    }

    @Override
    public void eliminar(int id) {
        client.delete()
                .uri("/detalles-pedido/{id}", id)
                .retrieve()
                .toBodilessEntity()
                .block();
    }
}
