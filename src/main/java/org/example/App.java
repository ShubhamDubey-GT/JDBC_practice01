package org.example;

import java.sql.*;

public class App {
    public static void main(String[] args) {
        ConfigReader config = new ConfigReader("db_config.properties");
        try (Connection conn = ConnectorMysql.getConnection(config)) {
            if (conn == null) {
                System.out.println("Failed to connect to DB.");
                return;
            }

            // 1. CREATE (Insert)
            String insertSQL = "INSERT INTO products (id, name, category, price) VALUES (?, ?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(insertSQL)) {
                stmt.setInt(1, 8);
                stmt.setString(2, "Kesar Mango");
                stmt.setString(3, "mango");
                stmt.setInt(4, 25);
                stmt.executeUpdate();
                System.out.println("Inserted Kesar Mango.");
            }

            // 2. READ (Select)
            String selectSQL = "SELECT * FROM products";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(selectSQL)) {
                System.out.println("\nAll Products:");
                while (rs.next()) {
                    System.out.printf("%d | %s | %s | %d%n",
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("category"),
                            rs.getInt("price")
                    );
                }
            }

            // 3. UPDATE
            String updateSQL = "UPDATE products SET price = ? WHERE name = ?";
            try (PreparedStatement stmt = conn.prepareStatement(updateSQL)) {
                stmt.setInt(1, 30);
                stmt.setString(2, "Kesar Mango");
                int rows = stmt.executeUpdate();
                System.out.println("\nUpdated rows: " + rows);
            }

            // 4. DELETE
            String deleteSQL = "DELETE FROM products WHERE name = ?";
            try (PreparedStatement stmt = conn.prepareStatement(deleteSQL)) {
                stmt.setString(1, "Kesar Mango");
                int rows = stmt.executeUpdate();
                System.out.println("\nDeleted rows: " + rows);
            }

        } catch (SQLException e) {
            System.out.println("Error during operations: " + e.getMessage());
        }
    }
}
