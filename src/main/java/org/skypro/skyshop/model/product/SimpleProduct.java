package org.skypro.skyshop.model.product;

import java.util.UUID;

public class SimpleProduct extends Product {
    public SimpleProduct(UUID id, String name) {
        super(id, name); // Передаем ID в родительский класс Product
    }

    @Override
    public String getSearchTerm() { return getName(); }

    @Override
    public String getContentType() { return "PRODUCT"; }
}