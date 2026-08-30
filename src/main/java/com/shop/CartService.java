package com.shop;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CartService {

    private final ProductRepository productRepository;
    private final Cart cart;

    public CartService(ProductRepository productRepository, Cart cart) {
        this.productRepository = productRepository;
        this.cart = cart;
    }

    public boolean add(Long id) {
        Optional<Product> product = productRepository.findById(id);
        if (product.isEmpty()) {
            return false;
        }

        cart.add(product.get());
        return true;
    }

    public boolean delete(Long id) {
        return cart.delete(id);
    }

    public List<Product> getProducts() {
        return cart.getProducts();
    }
}
