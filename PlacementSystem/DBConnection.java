import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/placement_db",
                "root",
                "9391036363!"
            );
            System.out.println("Connected to DB");
            return con;
        } catch (Exception e) {
            System.out.println("Error: " + e);
            return null;
        }
    }
}