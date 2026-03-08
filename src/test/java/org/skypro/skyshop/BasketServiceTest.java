package org.skypro.skyshop;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.service.BasketService;
import org.skypro.skyshop.service.StorageService;

import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BasketServiceTest {

    @Mock
    private ProductBasket productBasket;
    @Mock
    private StorageService storageService;

    @InjectMocks
    private BasketService basketService;

    @Test
    void addProduct_ShouldThrowException_WhenProductDoesNotExist() {
        UUID id = UUID.randomUUID();
        when(storageService.getProductById(id)).thenReturn(Optional.empty());

        assertThrows(NoSuchProductException.class, () -> basketService.addProduct(id));
    }

    @Test
    void addProduct_ShouldCallBasket_WhenProductExists() {
        UUID id = UUID.randomUUID();
        // Используем один и тот же ID для продукта и для запроса
        Product product = new SimpleProduct(id, "TestProduct", 100);
        when(storageService.getProductById(id)).thenReturn(Optional.of(product));

        basketService.addProduct(id);

        verify(productBasket, times(1)).addProduct(id);
    }

    @Test
    void getUserBasket_ShouldReturnEmpty_WhenBasketIsEmpty() {
        when(productBasket.getProducts()).thenReturn(Collections.emptyMap());

        var result = basketService.getUserBasket();

        assertThat(result.getItems()).isEmpty();
        assertThat(result.getTotal()).isZero();
    }

    @Test
    void getUserBasket_ShouldReturnCorrectBasket_WhenBasketHasItems() {
        UUID id = UUID.randomUUID();
        Product product = new SimpleProduct(id, "TestProduct", 150);

        // Корзина говорит, что у нас лежит 2 штуки товара с этим ID
        when(productBasket.getProducts()).thenReturn(Map.of(id, 2));
        // Склад возвращает сам товар по этому ID
        when(storageService.getProductById(id)).thenReturn(Optional.of(product));

        var result = basketService.getUserBasket();

        assertThat(result.getItems()).hasSize(1);
        assertThat(result.getTotal()).isEqualTo(300); // 150 * 2
    }
}