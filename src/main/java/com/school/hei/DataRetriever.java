package com.school.hei;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DataRetriever {
    private DBConnection connection;

    public DataRetriever() {
        this.connection = new DBConnection();
    }

    public List<Category> getAllCategories() {
        List<Category> categories = new ArrayList<>();
        String sql = "select id, name from product_category order by id";

        try (Connection conn = connection.getDBConnection();
            Statement statement = conn.createStatement();
            ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                Category category = new Category();
                category.setId(resultSet.getInt("id"));
                category.setName(resultSet.getString("name"));

                categories.add(category);
            }
        }
        catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }

        return categories;
   }

   public List<Product> getProductList (int page, int size) {
        List<Product> productList = new ArrayList<>();
       String sql = "SELECT p.id, p.name, p.price, p.creation_datetime, " +
               "pc.id as category_id, pc.name as category_name " +
               "FROM Product p " +
               "LEFT JOIN Product_category pc ON p.id = pc.product_id " +
               "WHERE pc.id IS NOT NULL " +
               "GROUP BY p.id, p.name, p.price, p.creation_datetime, pc.id, pc.name " +
               "ORDER BY p.id LIMIT ? OFFSET ?";

       int offset = (page - 1) * size;

        try (Connection conn = connection.getDBConnection();
            PreparedStatement preparedStatement = conn.prepareStatement(sql)) {
            preparedStatement.setInt(1, size);
            preparedStatement.setInt(2, offset);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    Product product = new Product();
                    product.setId(resultSet.getInt("id"));
                    product.setName(resultSet.getString("name"));

                    Timestamp timestamp = resultSet.getTimestamp("creation_datetime");
                    if (timestamp != null) {
                        product.setCreationDatetime(timestamp.toInstant());
                    }

                    if (!resultSet.wasNull()) {
                        Category category = new Category();
                        category.setId(resultSet.getInt("category_id"));
                        category.setName(resultSet.getString("category_name"));
                        product.setCategory(category);
                    }
                    productList.add(product);
                }
            }
        }
        catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }

        return productList;
   }
}
