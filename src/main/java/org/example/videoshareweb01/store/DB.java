/* Reverted to placeholder. DB helper removed to restore previous repository state. */

package org.example.videoshareweb01.store;

import java.sql.*;

public class DB {
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/videoshare?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String SERVER_JDBC_URL = "jdbc:mysql://localhost:3306/?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "200662.Gd";

    static {
        try {
            // ensure driver loaded
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
    }

    // initialize tables if missing
    public static void init() throws SQLException {
        try {
            try (Connection c = getConnection(); Statement s = c.createStatement()) {
                s.executeUpdate("CREATE TABLE IF NOT EXISTS users (username VARCHAR(100) PRIMARY KEY, password VARCHAR(255) NOT NULL)");
                s.executeUpdate("CREATE TABLE IF NOT EXISTS videos (id VARCHAR(64) PRIMARY KEY, owner VARCHAR(100) NOT NULL, title VARCHAR(255), description TEXT, is_public TINYINT(1) DEFAULT 0, filename VARCHAR(512), uploaded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, FOREIGN KEY (owner) REFERENCES users(username) ON DELETE CASCADE)");
                return;
            }
        } catch (SQLException ex) {
            String msg = ex.getMessage() == null ? "" : ex.getMessage();
            if (msg.contains("Unknown database") || msg.contains("Unknown schema")) {
                // try to create database then retry
                try (Connection c2 = DriverManager.getConnection(SERVER_JDBC_URL, DB_USER, DB_PASS); Statement s2 = c2.createStatement()) {
                    s2.executeUpdate("CREATE DATABASE IF NOT EXISTS videoshare CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci");
                }
                // retry creating tables
                try (Connection c = getConnection(); Statement s = c.createStatement()) {
                    s.executeUpdate("CREATE TABLE IF NOT EXISTS users (username VARCHAR(100) PRIMARY KEY, password VARCHAR(255) NOT NULL)");
                    s.executeUpdate("CREATE TABLE IF NOT EXISTS videos (id VARCHAR(64) PRIMARY KEY, owner VARCHAR(100) NOT NULL, title VARCHAR(255), description TEXT, is_public TINYINT(1) DEFAULT 0, filename VARCHAR(512), uploaded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, FOREIGN KEY (owner) REFERENCES users(username) ON DELETE CASCADE)");
                    return;
                }
            }
            throw ex;
        }
    }
}
