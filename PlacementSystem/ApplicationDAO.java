import java.sql.*;
import java.util.Scanner;

public class ApplicationDAO {

    // 🔍 Check Eligibility
    public static boolean isEligible(int studentId, int companyId) {
        try {
            Connection con = DBConnection.getConnection();

            // Get student CGPA
            PreparedStatement ps1 = con.prepareStatement(
                "SELECT cgpa FROM students WHERE id=?"
            );
            ps1.setInt(1, studentId);
            ResultSet rs1 = ps1.executeQuery();
            rs1.next();
            float studentCgpa = rs1.getFloat("cgpa");

            // Get company min CGPA
            PreparedStatement ps2 = con.prepareStatement(
                "SELECT min_cgpa FROM companies WHERE id=?"
            );
            ps2.setInt(1, companyId);
            ResultSet rs2 = ps2.executeQuery();
            rs2.next();
            float requiredCgpa = rs2.getFloat("min_cgpa");

            return studentCgpa >= requiredCgpa;

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
        return false;
    }

    // 📩 Apply to Company (WITH DUPLICATE CHECK)
    public static void apply(int studentId, int companyId) {
        try {
            Connection con = DBConnection.getConnection();

            // 🔴 Check Duplicate Application
            PreparedStatement check = con.prepareStatement(
                "SELECT * FROM applications WHERE student_id=? AND company_id=?"
            );
            check.setInt(1, studentId);
            check.setInt(2, companyId);

            ResultSet rsCheck = check.executeQuery();

            if (rsCheck.next()) {
                System.out.println("Already Applied ❌");
                return;
            }

            // 🔍 Eligibility Check
            if (!isEligible(studentId, companyId)) {
                System.out.println("Not Eligible ❌");
                return;
            }

            // ✅ Insert Application
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO applications(student_id,company_id,status) VALUES(?,?,?)"
            );

            ps.setInt(1, studentId);
            ps.setInt(2, companyId);
            ps.setString(3, "Applied");

            ps.executeUpdate();

            System.out.println("Applied Successfully ✅");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // 🧑‍💻 Apply from User Input
    public static void applyFromUser() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student ID: ");
        int sid = sc.nextInt();

        System.out.print("Enter Company ID: ");
        int cid = sc.nextInt();

        apply(sid, cid);
    }

    // 📊 View Applications (STEP 4)
    public static void viewApplications(int studentId) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM applications WHERE student_id=?"
            );

            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Your Applications ---");

            while (rs.next()) {
                System.out.println(
                    "App ID: " + rs.getInt("id") +
                    " | Company ID: " + rs.getInt("company_id") +
                    " | Status: " + rs.getString("status")
                );
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // 🛠️ Admin: Update Application Status
    public static void updateStatus() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Application ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Status (Selected/Rejected): ");
        String status = sc.next();

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "UPDATE applications SET status=? WHERE id=?"
            );

            ps.setString(1, status);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Status Updated ✅");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}