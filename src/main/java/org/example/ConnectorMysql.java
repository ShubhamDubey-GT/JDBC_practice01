package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectorMysql {
    private static Connection connection;

    public static Connection getConnection(ConfigReader config) {
        if (connection == null) {
            try {
                String url = config.get("db.url");
                String user = config.get("db.user");
                String password = config.get("db.password");
                connection = DriverManager.getConnection(url, user, password);
                System.out.println("Connection established.");
            } catch (SQLException e) {
                System.out.println("Database connection failed: " + e.getMessage());
            }
        }
        return connection;
    }
}
