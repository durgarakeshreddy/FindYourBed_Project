package Java_project;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // 1. Database Credentials (CHANGE THESE to your actual SQL details)
    private static final String URL = "jdbc:mysql://localhost:3306/find_your_bed_db";
    private static final String USER = "root";
    private static final String PASSWORD = "rakesh@123";

    // 2. Method to get connection
    public static Connection getConnection() {
        try {
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Return Connection
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("❌ Connection Failed! Check your database running status.");
            e.printStackTrace();
            return null;
        }
    }
}
