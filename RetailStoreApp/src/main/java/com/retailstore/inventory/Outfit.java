package com.retailstore.inventory;

public class Outfit extends Product {
    private String size;
    private String color;

    public Outfit(String productId, String name, double price, int quantity, String size, String color) {
        super(productId, name, price, quantity);
        this.size = size;
        this.color = color;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return super.toString() + ", Size: " + size + ", Color: " + color;
    }
}

