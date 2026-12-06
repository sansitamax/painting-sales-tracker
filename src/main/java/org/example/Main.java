package org.example;

import java.sql.*;

public class Main {
    public static void main(String[] args) throws SQLException {
        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:test.db")) {
            System.out.println("Connected to SQLite!");
        }
    }
}
