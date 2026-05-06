import java.util.Scanner;

public class Main {

    public static void studentMenu(int studentId) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- STUDENT MENU ---");
            System.out.println("1. Apply for Company");
            System.out.println("2. View Applications");
            System.out.println("3. Logout");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    ApplicationDAO.applyFromUser();
                    break;

                case 2:
                    ApplicationDAO.viewApplications(studentId);
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid ❌");
            }
        }
    }

    public static void adminMenu() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add Company");
            System.out.println("2. Update Application Status");
            System.out.println("3. Logout");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    CompanyDAO.addCompany();
                    break;

                case 2:
                    ApplicationDAO.updateStatus();
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid ❌");
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== LOGIN SYSTEM =====");
            System.out.println("1. Student Login");
            System.out.println("2. Admin Login");
            System.out.println("3. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Email: ");
                    String email = sc.next();

                    System.out.print("Enter Password: ");
                    String pass = sc.next();

                    int studentId = AuthDAO.studentLogin(email, pass);

                    if (studentId != -1) {
                        System.out.println("Login Success ✅");
                        studentMenu(studentId);
                    } else {
                        System.out.println("Invalid Credentials ❌");
                    }
                    break;

                case 2:
                    System.out.print("Enter Username: ");
                    String user = sc.next();

                    System.out.print("Enter Password: ");
                    String pwd = sc.next();

                    if (AuthDAO.adminLogin(user, pwd)) {
                        System.out.println("Admin Login Success ✅");
                        adminMenu();
                    } else {
                        System.out.println("Invalid Admin ❌");
                    }
                    break;

                case 3:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid Choice ❌");
            }
        }
    }
}