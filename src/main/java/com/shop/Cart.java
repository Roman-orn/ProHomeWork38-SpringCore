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

    public void delete(Long id) {
        boolean deleted = products.removeIf(product -> product.id.equals(id));

        if(!deleted){
            throw new ProductNotFoundInCartException ("Product not found in cart");
        }
    }

    public List<Product> getProducts() {
        return List.copyOf(products);
    }
}
