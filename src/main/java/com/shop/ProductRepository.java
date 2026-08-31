package com.shop;

import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ProductRepository {

    private static final ConcurrentHashMap<Long, Product> products = new ConcurrentHashMap<>();
    private static final AtomicLong counter = new AtomicLong(0);

    public void create(Product product) {
        product.id = counter.incrementAndGet();
        products.put(product.id, product);
    }

    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(products.get(id));
    }

    public Collection<Product> findAll() {
        return products.values();
    }
}
