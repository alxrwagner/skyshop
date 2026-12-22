package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
public class StorageService {
    private final Map<UUID, Product> products;
    private final Map<UUID, Article> articles;

    public StorageService() {
        this.products = new HashMap<>();
        this.articles = new HashMap<>();
        fillingArticles();
        fillingProducts();
    }

    public Map<UUID, Article> getArticles() {
        return articles;
    }

    public Map<UUID, Product> getProducts(){
        return products;
    }

    private void fillingProducts(){
        SimpleProduct product1 = new SimpleProduct("Сахар", 45, UUID.randomUUID());
        DiscountedProduct product3 = new DiscountedProduct("Хлеб", 120, 15, UUID.randomUUID());
        DiscountedProduct product4 = new DiscountedProduct("Молоко", 120, 20, UUID.randomUUID());
        SimpleProduct product5 = new SimpleProduct("Соль", 50, UUID.randomUUID());
        FixPriceProduct product2 = new FixPriceProduct("Масло", UUID.randomUUID());

        products.putAll(Map.of(
                product1.getId(), product1,
                product2.getId(), product2,
                product3.getId(), product3,
                product4.getId(), product4,
                product5.getId(), product5
        ));
    }

    public Map<UUID, Searchable> getAll(){
        Map<UUID, Searchable> all = new HashMap<>();
        all.putAll(products);
        all.putAll(articles);
        return all;
    }

    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(products.get(id));
    }

    private void fillingArticles(){
        Article coffeeArticle = new Article(
                "Как выбрать зерновой кофе",
                "Хороший кофе начинается со свежей обжарки. Если вы любите насыщенный кофе, обратите внимание на арабику. Настоящий кофе бодрит с утра.", UUID.randomUUID()
        );

        Article teaArticle = new Article(
                "Польза зелёного чая",
                "Зелёный чай содержит антиоксиданты и мягко тонизирует организм без резких скачков давления.", UUID.randomUUID()
        );

        Article laptopArticle = new Article(
                "Обзор игровых ноутбуков 2026 года",
                "Современный ноутбук должен иметь мощную видеокарту и хорошее охлаждение. Выбирая ноутбук для работы и игр, смотрите на экран.", UUID.randomUUID()
        );

        Article breadArticle = new Article(
                "Домашний хлеб на закваске",
                "Выпечка хлеба дома требует терпения, но аромат свежего хлеба стоит потраченного времени.", UUID.randomUUID()
        );

        Article phoneArticle = new Article(
                "Смартфоны с лучшей камерой",
                "Флагманские модели позволяют делать отличные снимки даже в темноте.", UUID.randomUUID()
        );

        articles.putAll(Map.of(
                coffeeArticle.getId(), coffeeArticle,
                teaArticle.getId(), teaArticle,
                laptopArticle.getId(), laptopArticle,
                breadArticle.getId(), breadArticle,
                phoneArticle.getId(), phoneArticle
        ));
    }
}
