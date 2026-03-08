package org.skypro.skyshop;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.service.SearchService;
import org.skypro.skyshop.service.StorageService;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
// [НОВОЕ] Эта аннотация убирает ошибку UnnecessaryStubbingException
@MockitoSettings(strictness = Strictness.LENIENT)
public class SearchServiceTest {

    @Mock
    private StorageService storageService;

    @InjectMocks
    private SearchService searchService;

    @Test
    void search_ShouldReturnEmpty_WhenStorageIsEmpty() {
        when(storageService.getAllProducts()).thenReturn(Collections.emptyList());

        Collection<SearchResult> results = searchService.search("Test");
        assertThat(results).isEmpty();
    }

    @Test
    void search_ShouldReturnEmpty_WhenNoMatchesFound() {
        Product p1 = new SimpleProduct(UUID.randomUUID(), "Apple", 100);
        when(storageService.getAllProducts()).thenReturn(List.of(p1));

        Collection<SearchResult> results = searchService.search("Banana");
        assertThat(results).isEmpty();
    }


    @Test
    void search_ShouldReturnProduct_WhenMatchExists() {
        String name = "Apple"; // Простое имя
        Product testProduct = new SimpleProduct(UUID.randomUUID(), name, 100);

        when(storageService.getAllProducts()).thenReturn(List.of(testProduct));


        Collection<SearchResult> results = searchService.search("Apple");

        assertThat(results).isNotEmpty();
        assertThat(results).hasSize(1);
    }
}