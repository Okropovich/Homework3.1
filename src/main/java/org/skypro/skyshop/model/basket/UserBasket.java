package org.skypro.skyshop.model.basket;

import org.skypro.skyshop.model.product.Product;
import java.util.List;

public class UserBasket {
    private final List<BasketItem> items;
    private final int total;

    public UserBasket(List<BasketItem> items) {
        this.items = items;
        this.total = items.stream()
                .mapToInt(item -> item.getProduct().getPrice() * item.getQuantity())
                .sum();
    }

    public List<BasketItem> getItems() { return items; }
    public int getTotal() { return total; }

    public static class BasketItem {
        private final Product product;
        private final int quantity;

        public BasketItem(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
        }

        public Product getProduct() { return product; }
        public int getQuantity() { return quantity; }
    }
}