//Garcia, Please record for the date of November 30, 2026, that I have finally ran the tempo test here!!! thank you!!!! I'm suffecting!!!
public class AuthTestTempo {

    //Debugger, Run the green triangle for pblic static bla bla here, it will run the first instance finally!!!
    public static void main(String[] args) {

        AccountStorage storage = new AccountStorage();
        AuthorizationService auth = new AuthorizationService(storage);

        // Create the first administrator
        auth.createInitialAdmin(
                "ADMIN001",
                "System Administrator",
                "admin@school.edu",
                "AdminPass123"
        );

        // Register a student
        boolean registered = auth.registerStudent(
                "STU001",
                "Juan Dela Cruz",
                "juan@school.edu",
                "StudentPass123"
        );

        System.out.println("Registered: " + registered);

        // Test student login
        User user = auth.login(
                "STU001",
                "StudentPass123"
        );

        if (user != null) {
            System.out.println("Login successful!");
            System.out.println("Name: " + user.getFullName());
            System.out.println("Role: " + user.getRole());
        } else {
            System.out.println("Login failed.");
        }

        // Test teacher account creation
        User admin = auth.login(
                "ADMIN001",
                "AdminPass123"
        );

        boolean teacherCreated = auth.createTeacherAccount(
                admin,
                "TEA001",
                "Teacher One",
                "teacher@school.edu",
                "TeacherPass123"
        );

        System.out.println("Teacher created: " + teacherCreated);
    }
}