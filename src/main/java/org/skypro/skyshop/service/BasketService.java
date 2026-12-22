package org.skypro.skyshop.service;

import org.skypro.skyshop.model.basket.BasketItem;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.product.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BasketService {
    private final ProductBasket basket;
    private final StorageService storageService;

    public BasketService(ProductBasket basket, StorageService storageService) {
        this.basket = basket;
        this.storageService = storageService;
    }

    public void addToBasket(UUID uuid) {
        Optional<Product> product = storageService.getProductById(uuid);
        if (!product.isPresent()) {
            throw new IllegalArgumentException("Product not found");
        } else {
            basket.add(product.get().getId());
        }
    }

    public UserBasket getUserBasket(){
        List<BasketItem> userBasket = basket.getGoods()
                .entrySet().stream()
                .map(entry -> {
                    Product product = storageService.getProductById(entry.getKey()).orElseThrow(() -> new IllegalArgumentException("Product not found"));
                    return new BasketItem(product, entry.getValue());
                }).toList();
        return new UserBasket(userBasket);
    }
}
