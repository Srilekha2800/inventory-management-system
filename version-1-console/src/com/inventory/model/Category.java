
package com.inventory.model;

public class Category {

    private int categoryId;
    private String categoryName;
    private String description;
    private boolean active;

    // Constructor
    public Category(int categoryId, String categoryName,
                    String description, boolean active) {

        validateCategoryId(categoryId);
        validateCategoryName(categoryName);

        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.description = description;
        this.active = active;
    }

    // Category ID
    public int getCategoryId() {
        return categoryId;
    }

    // Category Name
    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        validateCategoryName(categoryName);
        this.categoryName = categoryName;
    }

    // Description
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Active Status
    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // Validation methods
    private void validateCategoryName(String categoryName) {
        if (categoryName == null || categoryName.isBlank()) {
            throw new IllegalArgumentException(
                "Category name cannot be empty."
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
        return "Category ID: " + categoryId +
               "\nCategory Name: " + categoryName +
               "\nDescription: " + description +
               "\nActive: " + active;
    }
}
