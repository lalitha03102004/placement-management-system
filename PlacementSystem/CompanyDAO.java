import java.sql.*;
import java.util.Scanner;

public class CompanyDAO {

    public static void addCompany() {
        try {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Company Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Minimum CGPA: ");
            float cgpa = sc.nextFloat();

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO companies(name,min_cgpa) VALUES(?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setFloat(2, cgpa);

            ps.executeUpdate();

            System.out.println("Company Added ✅");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}