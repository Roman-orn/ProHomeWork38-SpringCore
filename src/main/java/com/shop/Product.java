package com.shop;

import java.math.BigDecimal;

public class Product {

    public Long id;
    public String name;
    public BigDecimal price;

    public Product(String name, BigDecimal price) {
        this.name = name;
        this.price = price;
    }
}
