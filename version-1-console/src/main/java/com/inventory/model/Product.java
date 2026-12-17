
package com.inventory.model;

import java.math.BigDecimal;

public class Product {

    private int productId;
    private String productName;
    private BigDecimal productPrice;
    private int currentStock;
    private int reorderLevel;
    private int categoryId;
    private boolean active;

    public Product(int productId, String productName,
                   BigDecimal productPrice, int currentStock,
                   int reorderLevel, int categoryId, boolean active) {

        validateProductName(productName);
        validateProductPrice(productPrice);
        validateStock(currentStock);
        validateReorderLevel(reorderLevel);
        validateCategoryId(categoryId);

        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.currentStock = currentStock;
        this.reorderLevel = reorderLevel;
        this.categoryId = categoryId;
        this.active = active;
    }

    // Product ID
    public int getProductId() {
        return productId;
    }

    // Product name
    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        validateProductName(productName);
        this.productName = productName;
    }

    // Product price
    public BigDecimal getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(BigDecimal productPrice) {
        validateProductPrice(productPrice);
        this.productPrice = productPrice;
    }

    // Current stock
    public int getCurrentStock() {
        return currentStock;
    }

    // No public setter for currentStock.
    // InventoryService will control stock changes later.

    // Reorder level
    public int getReorderLevel() {
        return reorderLevel;
    }

    public void setReorderLevel(int reorderLevel) {
        validateReorderLevel(reorderLevel);
        this.reorderLevel = reorderLevel;
    }

    // Category ID
    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        validateCategoryId(categoryId);
        this.categoryId = categoryId;
    }

    // Active status
    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // Validation methods

    private void validateProductName(String productName) {
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException(
                "Product name cannot be empty."
            );
        }
    }

    private void validateProductPrice(BigDecimal productPrice) {
        if (productPrice == null ||
            productPrice.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                "Product price cannot be null or negative."
            );
        }
    }

    private void validateStock(int currentStock) {
        if (currentStock < 0) {
            throw new IllegalArgumentException(
                "Current stock cannot be negative."
            );
        }
    }

    private void validateReorderLevel(int reorderLevel) {
        if (reorderLevel < 0) {
            throw new IllegalArgumentException(
                "Reorder level cannot be negative."
            );
        }
    }

    private void validateCategoryId(int categoryId) {
        if (categoryId <= 0) {
            throw new IllegalArgumentException(
                "Category ID must be greater than zero."
            );
        }
    }

    @Override
    public String toString() {
        return "Product ID: " + productId +
               "\nProduct Name: " + productName +
               "\nProduct Price: " + productPrice +
               "\nCurrent Stock: " + currentStock +
               "\nReorder Level: " + reorderLevel +
               "\nCategory ID: " + categoryId +
               "\nActive: " + active;
    }
}
