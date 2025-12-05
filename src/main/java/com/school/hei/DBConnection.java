package com.school.hei;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBConnection {
    public Connection getDBConnection() {
        String url = "jdbc:postgresql://localhost:5432/product_management_db";
        String username = "product_manager_user";
        String password = "123456";

        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            System.out.println("Connection successfully");
            return connection;
        } catch (Exception e) {
            System.out.println("Connection failed: " + e.getMessage());
        }
        return null;
    }

    public void closeResources(ResultSet resultSet, Statement statement, Connection connection) {
        if (resultSet != null) {
            try {
                resultSet.close();
                System.out.println("ResultSet closed");
            } catch (Exception e) {
                System.out.println("ResultSet close failed: " + e.getMessage());
            }
        }

        if (statement != null) {
            try {
                statement.close();
                System.out.println("Statement closed");
            } catch (Exception e) {
                System.out.println("Statement close failed: " + e.getMessage());
            }
        }

        if (connection != null) {
            try {
                connection.close();
                System.out.println("Connection closed");
            } catch (Exception e) {
                System.out.println("Connection close failed: " + e.getMessage());
            }
        }
    }
}