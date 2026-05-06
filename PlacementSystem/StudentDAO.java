import java.sql.*;
import java.util.Scanner;

public class StudentDAO {

    public static void registerStudent() {
        try {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter CGPA: ");
            float cgpa = sc.nextFloat();

            System.out.print("Enter Password: ");
            String password = sc.next();

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO students(name,email,cgpa,password) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setFloat(3, cgpa);
            ps.setString(4, password);

            ps.executeUpdate();

            System.out.println("Student Registered ✅");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}