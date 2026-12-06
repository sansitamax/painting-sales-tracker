package org.example;
import java.sql.*;

public class Db {

    private static final String URL = "JDBC:sqlite:sales.db";

    static Connection connect() throws SQLException{
        Connection conn = DriverManager.getConnection(URL);
        try (Statement st = conn.createStatement())
        {
            st.execute("PRAGMA foreign_keys = ON");
        }
        return conn;
    }

    static void createTables()
    {
        String customers = """
            CREATE TABLE IF NOT EXISTS customers (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                type TEXT
            )""";
        String paintings = """
                CREATE TABLE IF NOT EXISTS paintings (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    title TEXT NOT NULL,
                    price REAL NOT NULL
                )""";
        String orders = """
                CREATE TABLE IF NOT EXISTS paintings (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    customer_id INTEGER NOT NULL,
                    painting_id INTEGER NOT NULL,
                    order_date TEXT NOT NULL,
                    FOREIGN KEY (customer_id) REFERENCES customers(id),
                    FOREIGN KEY (painting_id) REFERENCES painting(id)
                )""";

        try(Connection conn = connect();
            Statement st = conn.createStatement())
        {
            st.execute(customers);
            st.execute(paintings);
            st.execute(orders);
            System.out.println("Tables ready.");
        }catch (SQLException e)
        {
            System.out.println("Database error: " + e.getMessage());
        }
    }


}



