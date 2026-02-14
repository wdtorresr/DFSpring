package com.uisrael.consumoDulceFac.service.impl;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.uisrael.consumoDulceFac.modelo.dto.request.EntregaRequestDTO;
import com.uisrael.consumoDulceFac.modelo.dto.response.EntregaResponseDTO;
import com.uisrael.consumoDulceFac.service.IEntregaServicio;

@Service
public class EntregaServicioImpl implements IEntregaServicio {

    private final WebClient client;

    public EntregaServicioImpl(WebClient client) {
        this.client = client;
    }

    @Override
    public List<EntregaResponseDTO> listar() {
        EntregaResponseDTO[] arr = client.get()
                .uri("/entregas")
                .retrieve()
                .bodyToMono(EntregaResponseDTO[].class)
                .block();

        return arr == null ? List.of() : Arrays.asList(arr);
    }

    @Override
    public void crear(EntregaRequestDTO dto) {
        try {
            client.post()
                  .uri("/entregas")
                  .bodyValue(dto)
                  .retrieve()
                  .toBodilessEntity()
                  .block();
        } catch (WebClientResponseException e) {
            System.out.println("STATUS: " + e.getStatusCode());
            System.out.println("BODY: " + e.getResponseBodyAsString());
            throw e;
        }
    }

    @Override
    public void eliminar(int id) {
        client.delete()
              .uri("/entregas/" + id)
              .retrieve()
              .toBodilessEntity()
              .block();
    }
}
