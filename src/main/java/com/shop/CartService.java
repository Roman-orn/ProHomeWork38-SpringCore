package com.shop;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    private final ProductRepository productRepository;
    private final Cart cart;

    public CartService(ProductRepository productRepository, Cart cart) {
        this.productRepository = productRepository;
        this.cart = cart;
    }

    public void add(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));

        cart.add(product);
    }

    public void delete(Long id) {
        cart.delete(id);
    }

    public List<Product> getProducts() {
        return cart.getProducts();
    }
}
