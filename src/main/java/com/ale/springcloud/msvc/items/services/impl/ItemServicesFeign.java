package com.ale.springcloud.msvc.items.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ale.springcloud.msvc.items.clients.ProductFeignClient;
import com.ale.springcloud.msvc.items.models.Item;
import com.ale.springcloud.msvc.items.models.Product;
import com.ale.springcloud.msvc.items.services.ItemService;

import feign.FeignException;

@Service
public class ItemServicesFeign implements ItemService {

    @Autowired
    private ProductFeignClient client;

    @Override
    public List<Item> findAll() {
        return client.findAll()
                .stream()
                .map(product -> new Item(product, new Random().nextInt(10) + 1))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Item> findById(Long id) {
        try {
            Product product = client.findById(id);
            return Optional.of(new Item(product, new Random().nextInt(10) + 1));

        } catch (FeignException e) {
            return Optional.empty();
        }

    }

}
