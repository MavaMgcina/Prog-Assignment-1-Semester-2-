package com.retailstore.inventory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InventoryManagerTest {

    private InventoryManager inventoryManager;

    @BeforeEach
    void setUp() {
        inventoryManager = new InventoryManager();
    }

    @Test
    void testAddProduct_Tool() {
        Tool tool = new Tool("T001", "Hammer", 15.00, 10, "Steel");
        assertTrue(inventoryManager.addProduct(tool));
        assertEquals(1, inventoryManager.getAllProducts().size());
        assertEquals(tool, inventoryManager.getProductById("T001").get());
    }

    @Test
    void testAddProduct_Outfit() {
        Outfit outfit = new Outfit("O001", "Work Jacket", 50.00, 5, "L", "Blue");
        assertTrue(inventoryManager.addProduct(outfit));
        assertEquals(1, inventoryManager.getAllProducts().size());
        assertEquals(outfit, inventoryManager.getProductById("O001").get());
    }

    @Test
    void testAddProduct_DuplicateId() {
        Tool tool1 = new Tool("T001", "Hammer", 15.00, 10, "Steel");
        inventoryManager.addProduct(tool1);
        Tool tool2 = new Tool("T001", "Screwdriver", 10.00, 20, "Plastic");
        assertFalse(inventoryManager.addProduct(tool2));
        assertEquals(1, inventoryManager.getAllProducts().size());
    }

    @Test
    void testGetProductById_Found() {
        Tool tool = new Tool("T001", "Hammer", 15.00, 10, "Steel");
        inventoryManager.addProduct(tool);
        assertTrue(inventoryManager.getProductById("T001").isPresent());
        assertEquals(tool, inventoryManager.getProductById("T001").get());
    }

    @Test
    void testGetProductById_NotFound() {
        assertFalse(inventoryManager.getProductById("NonExistent").isPresent());
    }

    @Test
    void testUpdateProductPrice() {
        Tool tool = new Tool("T001", "Hammer", 15.00, 10, "Steel");
        inventoryManager.addProduct(tool);
        assertTrue(inventoryManager.updateProductPrice("T001", 18.50));
        assertEquals(18.50, inventoryManager.getProductById("T001").get().getPrice());
    }

    @Test
    void testUpdateProductQuantity() {
        Outfit outfit = new Outfit("O001", "Work Jacket", 50.00, 5, "L", "Blue");
        inventoryManager.addProduct(outfit);
        assertTrue(inventoryManager.updateProductQuantity("O001", 7));
        assertEquals(7, inventoryManager.getProductById("O001").get().getQuantity());
    }

    @Test
    void testUpdateToolMaterial() {
        Tool tool = new Tool("T001", "Hammer", 15.00, 10, "Steel");
        inventoryManager.addProduct(tool);
        assertTrue(inventoryManager.updateToolMaterial("T001", "Alloy"));
        assertEquals("Alloy", ((Tool) inventoryManager.getProductById("T001").get()).getMaterial());
    }

    @Test
    void testUpdateOutfitSize() {
        Outfit outfit = new Outfit("O001", "Work Jacket", 50.00, 5, "L", "Blue");
        inventoryManager.addProduct(outfit);
        assertTrue(inventoryManager.updateOutfitSize("O001", "XL"));
        assertEquals("XL", ((Outfit) inventoryManager.getProductById("O001").get()).getSize());
    }

    @Test
    void testUpdateOutfitColor() {
        Outfit outfit = new Outfit("O001", "Work Jacket", 50.00, 5, "L", "Blue");
        inventoryManager.addProduct(outfit);
        assertTrue(inventoryManager.updateOutfitColor("O001", "Red"));
        assertEquals("Red", ((Outfit) inventoryManager.getProductById("O001").get()).getColor());
    }

    @Test
    void testUpdateNonExistentProduct() {
        assertFalse(inventoryManager.updateProductPrice("NonExistent", 10.0));
        assertFalse(inventoryManager.updateProductQuantity("NonExistent", 5));
        assertFalse(inventoryManager.updateToolMaterial("NonExistent", "Wood"));
        assertFalse(inventoryManager.updateOutfitSize("NonExistent", "S"));
        assertFalse(inventoryManager.updateOutfitColor("NonExistent", "Green"));
    }

    @Test
    void testUpdateWrongProductType() {
        Tool tool = new Tool("T001", "Hammer", 15.00, 10, "Steel");
        inventoryManager.addProduct(tool);
        Outfit outfit = new Outfit("O001", "Work Jacket", 50.00, 5, "L", "Blue");
        inventoryManager.addProduct(outfit);

        assertFalse(inventoryManager.updateOutfitSize("T001", "M")); // Trying to update outfit size on a tool
        assertFalse(inventoryManager.updateToolMaterial("O001", "Iron")); // Trying to update tool material on an outfit
    }

    @Test
    void testGetAllProducts() {
        assertTrue(inventoryManager.getAllProducts().isEmpty());

        Tool tool = new Tool("T001", "Hammer", 15.00, 10, "Steel");
        Outfit outfit = new Outfit("O001", "Work Jacket", 50.00, 5, "L", "Blue");
        inventoryManager.addProduct(tool);
        inventoryManager.addProduct(outfit);

        assertEquals(2, inventoryManager.getAllProducts().size());
        assertTrue(inventoryManager.getAllProducts().contains(tool));
        assertTrue(inventoryManager.getAllProducts().contains(outfit));
    }
}

