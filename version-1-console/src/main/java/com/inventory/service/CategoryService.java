package com.inventory.service;

import com.inventory.dao.CategoryDAO;
import com.inventory.model.Category;
import java.sql.SQLException;
import java.util.List;

public class CategoryService {
    
    private final CategoryDAO categoryDAO;

    public CategoryService(CategoryDAO categoryDAO)
    {
        this.categoryDAO = categoryDAO;
    }

    public int addCategory(String name, String description) throws SQLException {

        String validName = validateName(name);
        String validDescription = normalizeDescription(description);

        if(categoryDAO.existsByName(validName))
        {
            throw new IllegalArgumentException(
                "Category already exists."
            );
        }

        Category category = new Category(validName, validDescription);

        return categoryDAO.addCategory(category);
    }

    // 2. View all active categories
    public List<Category> getAllCategories() throws SQLException {

        return categoryDAO.getAllCategories();
    }

    // 3. Search Category By ID
    public Category getCategoryById(int categoryId) throws SQLException {

        validateId(categoryId);

        Category category = categoryDAO.getCategoryById(categoryId);

        if(category == null || !category.isActive()) {
            throw new IllegalArgumentException (
                "Active Category not found."
            );
        }
        return category;

    }

    public boolean updateCategory(int categoryId, String name, String description) throws SQLException {

        validateId(categoryId);

        String validName = validateName(name);
        String validDescription = normalizeDescription(description);

        Category existingCategory = categoryDAO.getCategoryById(categoryId);

        if(existingCategory == null || !existingCategory.isActive())
        {
            throw new IllegalArgumentException (
                "Active category not found."
            );
        }

        if(categoryDAO.existsByNameExceptById(validName, categoryId)) 
        {
            throw new IllegalArgumentException (
                "Another category already uses this name."
            );
        }

        Category updatedCategory = new Category(
            categoryId,
            validName,
            validDescription,
            true
        );

        return categoryDAO.updateCategory(updatedCategory);
        
    }

    // 5. Deactivate category
    public boolean deactivateCategory(int categoryId)
            throws SQLException {

        validateId(categoryId);

        Category category = categoryDAO.getCategoryById(categoryId);

        if (category == null || !category.isActive()) {
            throw new IllegalArgumentException(
                "Active category not found."
            );
        }

        if (categoryDAO.hasActiveProducts(categoryId)) {
            throw new IllegalStateException(
                "Cannot deactivate category because active products "
                + "are assigned to it."
            );
        }

        return categoryDAO.deactivateCategory(categoryId);
    }

    // Common validation: Category name
    private String validateName(String name) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                "Category name cannot be empty."
            );
        }

        String trimmedName = name.trim();

        if (trimmedName.length() > 100) {
            throw new IllegalArgumentException(
                "Category name cannot exceed 100 characters."
            );
        }

        return trimmedName;
    }

     // Common validation: Category ID
    private void validateId(int categoryId) {

        if (categoryId <= 0) {
            throw new IllegalArgumentException(
                "Category ID must be positive."
            );
        }
    }

     // Normalize Description but it is optional
    private String normalizeDescription(String description) {

        if (description == null || description.isBlank()) {
            return null;
        }

        return description.trim();
    }
}
