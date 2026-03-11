package org.skypro.skyshop.service;

import org.springframework.stereotype.Service;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.exception.NoSuchProductException;
import java.util.UUID;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BasketService {
    private final ProductBasket productBasket;
    private final StorageService storageService;

    public BasketService(ProductBasket productBasket, StorageService storageService) {
        this.productBasket = productBasket;
        this.storageService = storageService;
    }

    public void addProduct(UUID id) {
        if (storageService.getProductById(id).isEmpty()) {
            throw new NoSuchProductException("Продукт не найден");
        }
        productBasket.addProduct(id);
    }

    public UserBasket getUserBasket() {
        List<UserBasket.BasketItem> items = productBasket.getProducts().entrySet().stream()
                .map(entry -> storageService.getProductById(entry.getKey())
                        .map(product -> new UserBasket.BasketItem(product, entry.getValue()))
                        .orElseThrow())
                .collect(Collectors.toList());
        return new UserBasket(items);
    }
}