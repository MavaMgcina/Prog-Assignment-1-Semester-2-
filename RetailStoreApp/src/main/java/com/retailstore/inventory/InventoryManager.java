package com.retailstore.inventory;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InventoryManager {
    private List<Product> products;

    public InventoryManager() {
        this.products = new ArrayList<>();
    }

    public boolean addProduct(Product product) {
        if (product == null || getProductById(product.getProductId()).isPresent()) {
            return false; // Product is null or ID already exists
        }
        products.add(product);
        return true;
    }

    public Optional<Product> getProductById(String productId) {
        return products.stream()
                       .filter(p -> p.getProductId().equals(productId))
                       .findFirst();
    }

    public boolean updateProductPrice(String productId, double newPrice) {
        Optional<Product> productOpt = getProductById(productId);
        if (productOpt.isPresent()) {
            productOpt.get().setPrice(newPrice);
            return true;
        }
        return false;
    }

    public boolean updateProductQuantity(String productId, int newQuantity) {
        Optional<Product> productOpt = getProductById(productId);
        if (productOpt.isPresent()) {
            productOpt.get().setQuantity(newQuantity);
            return true;
        }
        return false;
    }

    public boolean updateToolMaterial(String productId, String newMaterial) {
        Optional<Product> productOpt = getProductById(productId);
        if (productOpt.isPresent() && productOpt.get() instanceof Tool) {
            ((Tool) productOpt.get()).setMaterial(newMaterial);
            return true;
        }
        return false;
    }

    public boolean updateOutfitSize(String productId, String newSize) {
        Optional<Product> productOpt = getProductById(productId);
        if (productOpt.isPresent() && productOpt.get() instanceof Outfit) {
            ((Outfit) productOpt.get()).setSize(newSize);
            return true;
        }
        return false;
    }

    public boolean updateOutfitColor(String productId, String newColor) {
        Optional<Product> productOpt = getProductById(productId);
        if (productOpt.isPresent() && productOpt.get() instanceof Outfit) {
            ((Outfit) productOpt.get()).setColor(newColor);
            return true;
        }
        return false;
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }
}

