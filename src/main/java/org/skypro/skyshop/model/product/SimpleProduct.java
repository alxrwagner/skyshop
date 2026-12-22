package org.skypro.skyshop.model.product;


import java.util.UUID;

public class SimpleProduct extends Product {

    private int cost;

    public SimpleProduct(String title, int cost, UUID id) {
        super(title, id);
        if (cost <= 0){
            throw new IllegalArgumentException("Стоимость товара не может быть меньше или равна 0");
        }
        this.cost = cost;
        this.isSpecial = false;
    }

    @Override
    public int getPrice() {
        return cost;
    }

    @Override
    public boolean getIsSpecial() {
        return isSpecial;
    }

    @Override
    public String toString() {
        return getTitle() + " : " + cost;
    }
}

