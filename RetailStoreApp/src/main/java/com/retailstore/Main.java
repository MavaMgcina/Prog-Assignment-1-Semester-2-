package com.retailstore;

import com.retailstore.inventory.InventoryManager;
import com.retailstore.inventory.Outfit;
import com.retailstore.inventory.Product;
import com.retailstore.inventory.Tool;
import com.retailstore.util.InputHandler;

import java.util.Optional;

public class Main {
    private static InventoryManager inventoryManager = new InventoryManager();

    public static void main(String[] args) {
        runApplication();
    }

    private static void runApplication() {
        int choice;
        do {
            displayMainMenu();
            choice = InputHandler.getIntegerInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addNewProduct();
                    break;
                case 2:
                    updateProductInformation();
                    break;
                case 3:
                    viewAllProducts();
                    break;
                case 4:
                    System.out.println("Exiting application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            System.out.println(); // New line for better readability
        } while (choice != 4);

        InputHandler.closeScanner();
    }

    private static void displayMainMenu() {
        System.out.println("--- Retail Store Inventory Management ---");
        System.out.println("1. Add New Product");
        System.out.println("2. Update Product Information");
        System.out.println("3. View All Products");
        System.out.println("4. Exit");
        System.out.println("-----------------------------------------");
    }

    private static void addNewProduct() {
        System.out.println("--- Add New Product ---");
        String productId = InputHandler.getStringInput("Enter Product ID: ");

        if (inventoryManager.getProductById(productId).isPresent()) {
            System.out.println("Error: Product with ID " + productId + " already exists.");
            return;
        }

        String name = InputHandler.getStringInput("Enter Product Name: ");
        double price = InputHandler.getDoubleInput("Enter Price: ");
        int quantity = InputHandler.getIntegerInput("Enter Quantity: ");

        System.out.println("Select Product Type:");
        System.out.println("1. Tool");
        System.out.println("2. Outfit");
        int typeChoice = InputHandler.getIntegerInput("Enter type choice: ");

        Product newProduct = null;
        switch (typeChoice) {
            case 1:
                String material = InputHandler.getStringInput("Enter Material: ");
                newProduct = new Tool(productId, name, price, quantity, material);
                break;
            case 2:
                String size = InputHandler.getStringInput("Enter Size: ");
                String color = InputHandler.getStringInput("Enter Color: ");
                newProduct = new Outfit(productId, name, price, quantity, size, color);
                break;
            default:
                System.out.println("Invalid product type. Product not added.");
                return;
        }

        if (newProduct != null && inventoryManager.addProduct(newProduct)) {
            System.out.println("Product added successfully!");
        } else {
            System.out.println("Failed to add product.");
        }
    }

    private static void updateProductInformation() {
        System.out.println("--- Update Product Information ---");
        String productId = InputHandler.getStringInput("Enter Product ID to update: ");
        Optional<Product> productOpt = inventoryManager.getProductById(productId);

        if (!productOpt.isPresent()) {
            System.out.println("Product with ID " + productId + " not found.");
            return;
        }

        Product productToUpdate = productOpt.get();
        System.out.println("Current Product Details: " + productToUpdate);

        System.out.println("Select attribute to update:");
        System.out.println("1. Price");
        System.out.println("2. Quantity");
        if (productToUpdate instanceof Tool) {
            System.out.println("3. Material");
        } else if (productToUpdate instanceof Outfit) {
            System.out.println("3. Size");
            System.out.println("4. Color");
        }

        int updateChoice = InputHandler.getIntegerInput("Enter your choice: ");
        boolean updated = false;

        switch (updateChoice) {
            case 1:
                double newPrice = InputHandler.getDoubleInput("Enter new Price: ");
                updated = inventoryManager.updateProductPrice(productId, newPrice);
                break;
            case 2:
                int newQuantity = InputHandler.getIntegerInput("Enter new Quantity: ");
                updated = inventoryManager.updateProductQuantity(productId, newQuantity);
                break;
            case 3:
                if (productToUpdate instanceof Tool) {
                    String newMaterial = InputHandler.getStringInput("Enter new Material: ");
                    updated = inventoryManager.updateToolMaterial(productId, newMaterial);
                } else if (productToUpdate instanceof Outfit) {
                    String newSize = InputHandler.getStringInput("Enter new Size: ");
                    updated = inventoryManager.updateOutfitSize(productId, newSize);
                }
                break;
            case 4:
                if (productToUpdate instanceof Outfit) {
                    String newColor = InputHandler.getStringInput("Enter new Color: ");
                    updated = inventoryManager.updateOutfitColor(productId, newColor);
                }
                break;
            default:
                System.out.println("Invalid update choice.");
        }

        if (updated) {
            System.out.println("Product information updated successfully!");
        } else {
            System.out.println("Failed to update product information or invalid choice.");
        }
    }

    private static void viewAllProducts() {
        System.out.println("--- All Products in Inventory ---");
        if (inventoryManager.getAllProducts().isEmpty()) {
            System.out.println("No products in inventory.");
            return;
        }
        for (Product product : inventoryManager.getAllProducts()) {
            System.out.println(product);
        }
        System.out.println("-----------------------------------");
    }
}

