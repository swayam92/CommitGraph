import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseManager {
    private static final Properties properties = new Properties();

    // This static block runs once when the class is loaded to read the properties file
    static {
        try (FileInputStream fis = new FileInputStream("db.properties")) {
            properties.load(fis);
        } catch (IOException e) {
            System.err.println("Error: Could not load db.properties file!");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        // Read the keys dynamically from the properties file
        String url = properties.getProperty("db.url");
        String user = properties.getProperty("db.user");
        String password = properties.getProperty("db.password");

        return DriverManager.getConnection(url, user, password);
    }
}