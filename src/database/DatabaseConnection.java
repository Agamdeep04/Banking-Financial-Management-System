package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
            System.getenv().getOrDefault(
                    "DB_URL",
                    "jdbc:mysql://localhost:3306/BankingManagementSystem"
            );

    private static final String USER = System.getenv("DB_USER");
    private static final String PASS = System.getenv("DB_PASSWORD");

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError(
                    "MySQL JDBC Driver not found: " + e.getMessage()
            );
        }
    }

    public static Connection getConnection() throws SQLException {
        if (USER == null || USER.isBlank() || PASS == null || PASS.isBlank()) {
            throw new SQLException(
                    "Database credentials are not configured. Set DB_USER and DB_PASSWORD environment variables."
            );
        }

        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static void close(AutoCloseable... resources) {

        for (AutoCloseable resource : resources) {

            if (resource != null) {

                try {
                    resource.close();
                } catch (Exception e) {
                    System.out.println(
                            "Resource closing error: " + e.getMessage()
                    );
                }
            }
        }
    }
}
