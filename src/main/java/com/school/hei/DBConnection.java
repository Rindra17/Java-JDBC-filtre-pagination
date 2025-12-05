package com.school.hei;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public Connection getDBConnection() {
        String url = "jdbc:postgresql://localhost:5432/product_management_db";
        String username = "product_manager_user";
        String password = "123456";

        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            System.out.println("Connection successfully");
            return connection;
        }
        catch (Exception e) {
            System.out.println("Connection failed: " + e.getMessage());
        }
        return null;
    }

    public void closeDBConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Connection closed");
            }
            catch (Exception e) {
                System.out.println("Connection close failed: " + e.getMessage());
            }
        }
    }
}
