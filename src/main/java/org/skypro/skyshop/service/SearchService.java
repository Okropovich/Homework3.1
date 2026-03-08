package org.skypro.skyshop.service;

import org.skypro.skyshop.model.search.SearchResult;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.stream.Collectors;

@Service
public class SearchService {
    private final StorageService storageService;

    public SearchService(StorageService storageService) {
        this.storageService = storageService;
    }

    public Collection<SearchResult> search(String query) {
        return storageService.getAllProducts().stream()
                .filter(product -> product.getName().toLowerCase().contains(query.toLowerCase())) // Ищем без учета регистра
                .map(SearchResult::fromSearchable) // Превращаем продукт в результат поиска
                .collect(Collectors.toList());
    }
}