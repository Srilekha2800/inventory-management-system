
package com.inventory.model;

import java.time.LocalDateTime;

public class StockTransaction {

    private final int transactionId;
    private final int productId;
    private final int userId;
    private final TransactionType type;
    private final int quantity;
    private final LocalDateTime createdAt;

    // Constructor
    public StockTransaction(int transactionId, int productId, int userId,
                            TransactionType type, int quantity,
                            LocalDateTime createdAt) {

        validateTransactionId(transactionId);
        validateProductId(productId);
        validateUserId(userId);
        validateType(type);
        validateQuantity(quantity);
        validateCreatedAt(createdAt);

        this.transactionId = transactionId;
        this.productId = productId;
        this.userId = userId;
        this.type = type;
        this.quantity = quantity;
        this.createdAt = createdAt;
    }

    // Getters
    public int getTransactionId() {
        return transactionId;
    }

    public int getProductId() {
        return productId;
    }

    public int getUserId() {
        return userId;
    }

    public TransactionType getType() {
        return type;
    }

    public int getQuantity() {
        return quantity;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // Validation methods
    private void validateTransactionId(int transactionId) {
        if (transactionId <= 0) {
            throw new IllegalArgumentException(
                "Transaction ID must be greater than zero."
            );
        }
    }

    private void validateProductId(int productId) {
        if (productId <= 0) {
            throw new IllegalArgumentException(
                "Product ID must be greater than zero."
            );
        }
    }

    private void validateUserId(int userId) {
        if (userId <= 0) {
            throw new IllegalArgumentException(
                "User ID must be greater than zero."
            );
        }
    }

    private void validateType(TransactionType type) {
        if (type == null) {
            throw new IllegalArgumentException(
                "Transaction type cannot be null."
            );
        }
    }

    private void validateQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Transaction quantity must be greater than zero."
            );
        }
    }

    private void validateCreatedAt(LocalDateTime createdAt) {
        if (createdAt == null) {
            throw new IllegalArgumentException(
                "Transaction date and time cannot be null."
            );
        }
    }

    // Display transaction details
    @Override
    public String toString() {
        return "Transaction ID: " + transactionId +
               "\nProduct ID: " + productId +
               "\nUser ID: " + userId +
               "\nTransaction Type: " + type +
               "\nQuantity: " + quantity +
               "\nCreated At: " + createdAt;
    }
}
