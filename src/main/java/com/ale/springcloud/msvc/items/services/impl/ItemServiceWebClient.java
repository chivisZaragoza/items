package com.ale.springcloud.msvc.items.services.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

import org.springframework.context.annotation.Primary;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClient.Builder;

import com.ale.springcloud.msvc.items.models.Item;
import com.ale.springcloud.msvc.items.models.Product;
import com.ale.springcloud.msvc.items.services.ItemService;

@Primary
@Service
public class ItemServiceWebClient implements ItemService {

    private final WebClient.Builder webClient;

    public ItemServiceWebClient(Builder webClient) {
        this.webClient = webClient;
    }

    @Override
    public List<Item> findAll() {
        return this.webClient.build()
                .get()
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToFlux(Product.class)
                .map(product -> new Item(product, new Random().nextInt(10) + 1))
                .collectList()
                .block();
    }

    @Override
    public Optional<Item> findById(Long id) {
        Map<String, Long> params = new HashMap<>();
        params.put("id", id);
        try {
            return this.webClient.build()
                    .get()
                    .uri("/{id}", params)
                    .accept(MediaType.APPLICATION_JSON)
                    .retrieve()
                    .bodyToMono(Product.class)
                    .map(product -> new Item(product, new Random().nextInt(10) + 1))
                    .blockOptional();
        } catch (Exception e) {
            return Optional.empty();
        }

    }

}
