package org.skypro.skyshop.model.basket;

import org.skypro.skyshop.model.product.Product;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.util.*;

@SessionScope
@Component
public class ProductBasket {
    private final Map<UUID, Integer> goods = new HashMap<>();

    public void add(UUID uuid){
        goods.merge(uuid, 1, Integer::sum);
    }

    public Map<UUID, Integer> getGoods(){
        return Collections.unmodifiableMap(goods);
    }
}
