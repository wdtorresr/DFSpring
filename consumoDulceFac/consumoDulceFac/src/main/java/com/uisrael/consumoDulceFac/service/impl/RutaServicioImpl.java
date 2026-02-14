package com.uisrael.consumoDulceFac.service.impl;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.consumoDulceFac.modelo.dto.request.RutaRequestDTO;
import com.uisrael.consumoDulceFac.modelo.dto.response.RutaResponseDTO;
import com.uisrael.consumoDulceFac.service.IRutaServicio;

@Service
public class RutaServicioImpl implements IRutaServicio {

    private final WebClient client;

    public RutaServicioImpl(WebClient client) {
        this.client = client;
    }

    @Override
    public List<RutaResponseDTO> listar() {
        RutaResponseDTO[] rutas = client.get()
                .uri("/rutas")
                .retrieve()
                .bodyToMono(RutaResponseDTO[].class)
                .block();

        return Arrays.asList(rutas);
    }

    @Override
    public void crear(RutaRequestDTO dto) {
        String resp = client.post()
            .uri("/rutas") // o "/ruta"
            .bodyValue(dto)
            .retrieve()
            .bodyToMono(String.class)
            .block();

        System.out.println("RESPUESTA BACKEND: " + resp);
    }


    @Override
    public void eliminar(int id) {
        client.delete()
                .uri("/rutas/" + id)
                .retrieve()
                .toBodilessEntity()
                .block();
    }
}
