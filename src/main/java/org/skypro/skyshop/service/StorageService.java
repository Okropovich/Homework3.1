package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;
import java.util.*;

@Service //
public class StorageService {
    private final Map<UUID, Product> products; //
    private final Map<UUID, Article> articles; //

    public StorageService() {
        this.products = new HashMap<>(); //
        this.articles = new HashMap<>(); //
        initStorage();
    }

    private void initStorage() {
        UUID id1 = UUID.randomUUID(); //
        products.put(id1, new SimpleProduct(id1, "Кроссовки"));

        UUID id2 = UUID.randomUUID();
        articles.put(id2, new Article(id2, "Гайд по Java", "Spring Boot - это круто."));
    }

    public Collection<Product> getAllProducts() { return products.values(); }
    public Collection<Article> getAllArticles() { return articles.values(); }

    public Collection<Searchable> getAllSearchable() {
        List<Searchable> all = new ArrayList<>();
        all.addAll(products.values());
        all.addAll(articles.values());
        return all;
    }
}