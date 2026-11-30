import java.util.Scanner;

public class StudentInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ===== LOGIN PAGE - Pareha sa HCDC Portal =====
        System.out.println("====================================");
        System.out.println("  WELCOME TO HCDC STUDENT PORTAL");
        System.out.println("====================================");
        System.out.println("        CROSSIAN LOG-IN");
        System.out.println("------------------------------------");
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();

        if (!email.equals("haron@hcdc.edu") || !password.equals("1234")) {
            System.out.println("\nWrong Email or Password!");
            sc.close();
            return;
        }

        System.out.println("\nLogin Successful! Welcome, Haron!");

        // ===== DASHBOARD - Pareha sa picture ni Manuel =====
        int choice = 0;
        while (choice != 7) {
            System.out.println("\n====================================");
            System.out.println("  HCDC STUDENT PORTAL - DASHBOARD");
            System.out.println("  Student: Haron Disomnong");
            System.out.println("====================================");
            System.out.println("1. Dashboard / Schedule");
            System.out.println("2. Grades");
            System.out.println("3. Evaluation");
            System.out.println("4. Teacher Evaluation");
            System.out.println("5. Enrollment History / Enroll");
            System.out.println("6. Subjects Offered / Payment Options");
            System.out.println("7. Logout");
            System.out.print("Pili-a (1-7): ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.println("\n--- Schedule for 1st Sem 2026-2027 ---");
                System.out.println("CC 102 - Computer Programming 1 - WF 08:00-10:00 - ITL 1");
                System.out.println("CC 101 - Introduction to Computing - WF 10:00-12:00 - ITL 3");
                System.out.println("GEC 101 - Readings in Philippine History - TTh 07:00-09:00 - J-605");
            } else if (choice == 2) {
                System.out.println("\n--- Grades ---");
                System.out.println("CC 102 - Computer Programming 1 : 1.5");
                System.out.println("CC 101 - Introduction to Computing : 1.75");
                System.out.println("GEC 101 - Readings in Phil. History : 2.0");
            } else if (choice == 3) {
                System.out.println("\n--- Evaluation ---");
                System.out.println("Status: Evaluated for 1st Semester");
            } else if (choice == 4) {
                System.out.println("\n--- Teacher Evaluation ---");
                System.out.println("Evaluate your teacher (1-5). Salamat!");
            } else if (choice == 5) {
                System.out.println("\n--- Enrollment History ---");
                System.out.println("2026-2027 1st Sem - Enrolled - BSIT 1");
            } else if (choice == 6) {
                System.out.println("\n--- Subjects Offered ---");
                System.out.println("CC 102, CC 101, GEC 101, PE 101");
                System.out.println("--- Payment Options ---");
                System.out.println("Cash / GCash / Bank Transfer");
            } else if (choice == 7) {
                System.out.println("\nLogging out... Bye Haron!");
            } else {
                System.out.println("Invalid! Pili lang 1-7.");
            }
        }
        sc.close();
    }
}