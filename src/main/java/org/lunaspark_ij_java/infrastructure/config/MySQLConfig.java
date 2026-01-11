package org.lunaspark_ij_java.infrastructure.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQLConfig {

    // Database credentials
    private static final String DB_URL = "jdbc:mysql://localhost:3306/your_database_name";
    private static final String USER = "your_username";
    private static final String PW = "your_password";

    public static void main(String[] args) {
        Connection connection = null;

        try {
            // Load the JDBC driver (optional for modern JDBC versions, but good practice)
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("MySQL JDBC Driver Registered!");

            // Establish the connection
            connection = DriverManager.getConnection(DB_URL, USER, PW);
            System.out.println("Connection to MySQL established successfully!");

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found in your classpath.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Failed to establish connection to MySQL.");
            e.printStackTrace();
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                    System.out.println("Connection closed.");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
