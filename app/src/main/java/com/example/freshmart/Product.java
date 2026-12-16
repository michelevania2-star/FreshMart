package com.example.freshmart;

import java.io.Serializable;

public class Product implements Serializable {
    private int id;
    private String name;
    private int stock;
    private double price;
    private int selectedQuantity;

    public Product(int id, String name, int stock, double price) {
        this.id = id;
        this.name = name;
        this.stock = stock;
        this.price = price;
        this.selectedQuantity = 0;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getStock() { return stock; }
    public double getPrice() { return price; }
    public int getSelectedQuantity() { return selectedQuantity; }

    public void setSelectedQuantity(int selectedQuantity) {
        this.selectedQuantity = selectedQuantity;
    }

    public double getSubtotal() {
        return this.price * this.selectedQuantity;
    }
}