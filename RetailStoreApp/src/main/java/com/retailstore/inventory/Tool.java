package com.retailstore.inventory;

public class Tool extends Product {
    private String material;

    public Tool(String productId, String name, double price, int quantity, String material) {
        super(productId, name, price, quantity);
        this.material = material;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    @Override
    public String toString() {
        return super.toString() + ", Material: " + material;
    }
}

