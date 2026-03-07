package org.skypro.skyshop.service;

import org.skypro.skyshop.model.basket.*;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;
import org.skypro.skyshop.exception.NoSuchProductException;

@Service
public class BasketService {
    private final ProductBasket productBasket;
    private final StorageService storageService;

    public BasketService(ProductBasket productBasket, StorageService storageService) {
        this.productBasket = productBasket;
        this.storageService = storageService;
    }

    public void addProduct(UUID id) {

        storageService.getProductById(id)
                .orElseThrow(() -> new NoSuchProductException("Товар с id " + id + " не найден"));

        productBasket.addProduct(id);
    }

    public UserBasket getUserBasket() {
        List<BasketItem> items = productBasket.getProducts().entrySet().stream()
                .map(entry -> {

                    var product = storageService.getProductById(entry.getKey())
                            .orElseThrow(() -> new NoSuchProductException("Товар не найден при формировании корзины"));
                    return new BasketItem(product, entry.getValue());
                })
                .collect(Collectors.toList());
        return new UserBasket(items);
    }
}