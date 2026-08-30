package com.shop;

public class Product {

    public Long id;
    public String name;
    public double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}
