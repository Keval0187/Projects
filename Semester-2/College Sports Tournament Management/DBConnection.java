package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/collegesportstournamenthub";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";
    private static Connection connection = null;

    private DBConnection() {}

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                System.out.println("\n========================================================");
                System.out.println("Database Connected Successfully.");
                System.out.println("========================================================");
            }
        } catch (ClassNotFoundException e) {
            System.out.println("\nMySQL JDBC Driver Not Found.\n" + e.getMessage());
        } catch (SQLException e) {
            System.out.println("\nDatabase Connection Failed.\n" + e.getMessage());
        }
        return connection;
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("\n========================================================");
                System.out.println("Database Connection Closed Successfully.");
                System.out.println("========================================================");
            }
        } catch (SQLException e) {
            System.out.println("Error While Closing Database Connection.\n" + e.getMessage());
        }
    }
}