package com.uisrael.consumoDulceFac.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.consumoDulceFac.modelo.dto.request.ProductoRequestDTO;
import com.uisrael.consumoDulceFac.modelo.dto.response.ProductoResponseDTO;
import com.uisrael.consumoDulceFac.service.IProductoServicio;

@Service
public class ProductoServicioImpl implements IProductoServicio {

    private final WebClient client;

    public ProductoServicioImpl(WebClient client) {
        this.client = client;
    }

    @Override
    public List<ProductoResponseDTO> listar() {
        return client.get()
                .uri("/productos")
                .retrieve()
                .bodyToFlux(ProductoResponseDTO.class)
                .collectList()
                .block();
    }

    @Override
    public void crear(ProductoRequestDTO dto) {
        client.post()
                .uri("/productos")
                .bodyValue(dto)
                .retrieve()
                .toBodilessEntity()
                .block();
    }

    @Override
    public void eliminar(int id) {
        client.delete()
                .uri("/productos/{id}", id)
                .retrieve()
                .toBodilessEntity()
                .block();
    }
}
