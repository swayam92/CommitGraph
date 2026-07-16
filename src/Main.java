import java.sql.Connection;
import java.sql.SQLException;

public static void main(String[] args) {
    System.out.println("Connecting to database...");

    try {
        // Try to establish the connection
        Connection conn = DatabaseManager.getConnection();

        if (conn != null) {
            System.out.println("🎉 MySQL Connected Successfully!");
            conn.close(); // Good practice: always close the connection
        }
    } catch (SQLException e) {
        System.out.println("❌ Connection Failed!");
        e.printStackTrace();
    }
}