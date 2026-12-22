
package com.inventory.model;

public class Category {

    private final int categoryId;
    private final String categoryName;
    private final String description;
    private final boolean active;



    // Constructor for a new category
    public Category(String categoryName, String description)
    {
        this(0, categoryName, description,true);
    }

    // Constructor for an existing category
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

    // Description
    public String getDescription() {
        return description;
    }

    // Active Status
    public boolean isActive() {
        return active;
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
        if (categoryId < 0) {
            throw new IllegalArgumentException(
                "Category ID must be positive."
            );
        }
    }

    @Override
    public String toString() {
        return "Category{" +
                "categoryId=" + categoryId +
                ", categoryName='" + categoryName + '\'' +
                ", description='" + description + '\'' +
                ", active=" + active +
                '}';
    }
}
