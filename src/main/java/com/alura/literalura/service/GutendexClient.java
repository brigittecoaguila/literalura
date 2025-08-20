package com.alura.literalura.service;

import com.alura.literalura.gutendex.dto.GutendexResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Component
public class GutendexClient {
    private final WebClient client;

    public GutendexClient(WebClient gutendexClient) {
        this.client = gutendexClient;
    }

    public GutendexResponse searchBooks(String query) {
        String encoded = URLEncoder.encode(query, StandardCharsets.UTF_8);
        Mono<GutendexResponse> mono = client.get()
                .uri(uriBuilder -> uriBuilder.path("/books/")
                        .queryParam("search", encoded)
                        .build())
                .retrieve()
                .bodyToMono(GutendexResponse.class);

        return mono.block();
    }
}
