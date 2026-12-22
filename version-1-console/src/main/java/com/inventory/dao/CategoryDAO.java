package com.inventory.dao;

import com.inventory.model.Category;
import com.inventory.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

import java.util.List;
import java.util.ArrayList;

public class CategoryDAO {
    
    // 1.Add a category
    public int addCategory(Category category) throws SQLException
    {
        String sql = """
            INSERT INTO categories(name,description)
            VALUES(?, ?)

        """;

        try(Connection connection = DBConnection.getConnection();
            PreparedStatement statement = 
                connection.prepareStatement(sql,
                    Statement.RETURN_GENERATED_KEYS)) 
        {

            statement.setString(1, category.getCategoryName());
            statement.setString(2, category.getDescription());
                        
            int rowsAffected = statement.executeUpdate();

            if(rowsAffected == 0) {
                throw new SQLException("Category insertion failed.");
            }

            try(ResultSet keys = statement.getGeneratedKeys()) 
            {

                if(keys.next())
                {
                    return keys.getInt(1);
                }
            }
            throw new SQLException("category ID was not generated.");

        }
    }

    // 2.View all active categorues

    public List<Category> getAllCategories() throws SQLException {

        String sql = """
            SELECT category_id, name, description, active
            FROM categories
            WHERE active = TRUE
            ORDER BY category_id
            """;

            List<Category> categories = new ArrayList<>();

            try(Connection connection = DBConnection.getConnection();
                PreparedStatement statement  = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()) {

                    while(resultSet.next()) {
                        Category category = mapResultSetToCategory(resultSet);

                        categories.add(category);
                    }

            }
        return categories;

    }

    // 3. Search category by ID
    public Category getCategoryById(int categoryId) throws SQLException {
        String sql = """
            SELECT category_id, name, description, active
            FROM categories
            WHERE category_id = ?
            """;

        try(Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, categoryId);
            
            try(ResultSet resultSet = statement.executeQuery()) {
                if(resultSet.next()) {
                    return mapResultSetToCategory(resultSet);
                }
            }
        
        }
        return null;
    }  
    
    // 4. Check whetehr a catgeory name already exists

    public boolean existsByName(String name) throws SQLException {

        String sql = """
                SELECT COUNT(*)
                FROM categories
                WHERE LOWER(name) = LOWER(?)
            """;

        try(Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setString(1, name);

                try(ResultSet resultSet = statement.executeQuery()) {
                    if(resultSet.next()) {
                        return resultSet.getInt(1) > 0;
                    }
                }
            }
        return false;
    }

    // 5. Check duplicate name while updating

    public boolean existsByNameExceptById(String name, int categoryId) throws SQLException {
        
        String sql = """
        
            SELECT COUNT(*)
            FROM categories
            WHERE LOWER(name) = LOWER(?)
            AND category_id != ?
            """;
    
        try(Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql))
        {
            statement.setString(1,name);
            statement.setInt(2, categoryId);

            try(ResultSet resultSet = statement.executeQuery()) {
                if(resultSet.next()) {
                    return resultSet.getInt(1) > 0;
                }
            }
        }
        return false;
    }
    
    // 6. Update category
    public boolean updateCategory(Category category)
            throws SQLException {

        String sql = """
            UPDATE categories
            SET name = ?, description = ?
            WHERE category_id = ?
            AND active = TRUE
            """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                 connection.prepareStatement(sql)) {

            statement.setString(1, category.getCategoryName());
            statement.setString(2, category.getDescription());
            statement.setInt(3, category.getCategoryId());

            return statement.executeUpdate() > 0;
        }
    }


    // 7. Check whether active products use this category
    public boolean hasActiveProducts(int categoryId)
            throws SQLException {

        String sql = """
            SELECT COUNT(*)
            FROM products
            WHERE category_id = ?
            AND active = TRUE
            """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                 connection.prepareStatement(sql)) {

            statement.setInt(1, categoryId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return resultSet.getInt(1) > 0;
                }
            }
        }

        return false;
    }


    // 8. Deactivate category
    public boolean deactivateCategory(int categoryId)
            throws SQLException {

        String sql = """
            UPDATE categories
            SET active = FALSE
            WHERE category_id = ?
            AND active = TRUE
            """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                 connection.prepareStatement(sql)) {

            statement.setInt(1, categoryId);

            return statement.executeUpdate() > 0;
        }
    }

    // Common Method: Convert a database row into a category Object
    
    private Category mapResultSetToCategory(ResultSet resultSet) throws SQLException
    {
        int id = resultSet.getInt("category_id");
        String name = resultSet.getString("name");
        String description = resultSet.getString("description");
        boolean active = resultSet.getBoolean("active");

        return new Category(id, name, description, active);
    }

}
