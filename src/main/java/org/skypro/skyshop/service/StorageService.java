package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StorageService {
    private final Map<UUID, Product> products = new HashMap<>();
    private final Map<UUID, Article> articles = new HashMap<>();

    public StorageService() {
        // Инициализируем данные (обязательно с ценой для корзины!)
        UUID id1 = UUID.randomUUID();
        products.put(id1, new SimpleProduct(id1, "Кроссовки", 5000));

        UUID id2 = UUID.randomUUID();
        products.put(id2, new SimpleProduct(id2, "Кепка", 1500));

        UUID artId1 = UUID.randomUUID();
        articles.put(artId1, new Article(artId1, "Как выбрать кроссовки", "Лучший гайд по обуви..."));
    }

    public Collection<Product> getAllProducts() {
        return products.values();
    }

    public Collection<Article> getAllArticles() {
        return articles.values();
    }

    // Тот самый метод, который просил SearchService
    public Collection<Searchable> getAllSearchable() {
        List<Searchable> all = new ArrayList<>();
        all.addAll(products.values());
        all.addAll(articles.values());
        return all;
    }

    // Метод для работы корзины (Шаг 2 новой домашки)
    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(products.get(id));
    }
}