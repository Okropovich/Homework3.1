package org.skypro.skyshop.model.product;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;
import java.util.UUID;

public abstract class Product implements Searchable {
    private final UUID id;
    private final String name;

    public Product(UUID id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public UUID getId() { return id; }
    public String getName() { return name; }

    public abstract int getPrice();

    @Override
    @JsonIgnore
    public abstract String getSearchTerm();

    @Override
    @JsonIgnore
    public abstract String getContentType();
}