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
        Connection conn = null;
        Statement statement = null;
        ResultSet resultSet = null;

        try {
            conn = connection.getDBConnection();
            String sql = "select id, name from product_category order by id";
            statement = conn.createStatement();
            resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                Category category = new Category();
                category.setId(resultSet.getInt("id"));
                category.setName(resultSet.getString("name"));

                categories.add(category);
            }
            System.out.println("Number of categories: " + categories.size());
        }
        catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        finally {
            connection.closeResources(resultSet, statement, conn);
        }

        return categories;
   }

   public List<Product> getProductList (int page, int size) {
        List<Product> productList = new ArrayList<>();
        Connection conn = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            int offset = (page - 1) * size;

            conn = connection.getDBConnection();
            String sql = "select id, name, price, creation_datetime from Product order by id limit ? offset ?";
            preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setInt(1, size);
            preparedStatement.setInt(2, offset);

            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Product product = new Product();
                product.setId(resultSet.getInt("id"));
                product.setName(resultSet.getString("name"));
                Timestamp created = resultSet.getTimestamp("creation_datetime");
                if (created != null) {
                    product.setCreationDatetime(created.toInstant());
                }

                productList.add(product);
            }
        }
        catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        finally {
            connection.closeResources(resultSet, preparedStatement, conn);
        }

        return productList;
   }
}
