package com.uisrael.consumoDulceFac.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    WebClient webClient(WebClient.Builder builder) {
        // 🔥 Cambia el puerto/host si tu API corre en otro lado
        return builder.baseUrl("http://localhost:8080/api").build();
    }
}
