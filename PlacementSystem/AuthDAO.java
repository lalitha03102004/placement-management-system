import java.sql.*;

public class AuthDAO {

    // 🎓 Student Login
    public static int studentLogin(String email, String password) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT id FROM students WHERE email=? AND password=?"
            );

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("id"); // return student ID
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
        return -1;
    }

    // 🛠️ Admin Login
    public static boolean adminLogin(String username, String password) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM admin WHERE username=? AND password=?"
            );

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
        return false;
    }
}