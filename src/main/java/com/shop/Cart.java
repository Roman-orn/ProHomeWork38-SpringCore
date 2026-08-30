package com.shop;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Scope("prototype")
public class Cart {

    private final ArrayList<Product> products = new ArrayList<>();

    public void add(Product product) {
        products.add(product);
    }

    public boolean delete(Long id) {
        return products.removeIf(product ->
                product.id.equals(id)
        );
    }

    public List<Product> getProducts() {
        return List.copyOf(products);
    }
}
