package org.skypro.skyshop.model.product;


import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;

import java.util.Objects;
import java.util.UUID;

public abstract class Product implements Searchable {
    private final String title;
    protected boolean isSpecial;
    private final UUID id;

    public Product(String title, UUID id) {
        this.id = id;
        if (title == null || title.isBlank()){
            throw new IllegalArgumentException("Название продукта не может быть пустым");
        }
        this.title = title;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @JsonIgnore
    @Override
    public String getSearchTerm() {
        return getTitle();
    }

    @JsonIgnore
    @Override
    public String getTypeContent() {
        return "PRODUCT";
    }

    public abstract int getPrice();

    public abstract boolean getIsSpecial();

    @Override
    public UUID getId() {
        return id;
    }

    @Override
    public String toString() {
        return title;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o){
            return true;
        }
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(title, product.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }

}

