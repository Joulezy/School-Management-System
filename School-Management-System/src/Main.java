import java.util.Scanner;

public class Main{

    static Scanner input = new Scanner(System.in);

    static final int MAX_STUDENTS = 50;
    static final int MAX_SUBJECTS = 10;

    // Personal information
    static String[] studentIDs = new String[MAX_STUDENTS];
    static String[] studentNames = new String[MAX_STUDENTS];
    static String[] birthDates = new String[MAX_STUDENTS];
    static String[] genders = new String[MAX_STUDENTS];
    static String[] contactNumbers = new String[MAX_STUDENTS];
    static String[] emails = new String[MAX_STUDENTS];
    static String[] addresses = new String[MAX_STUDENTS];

    // Academic information
    static String[] studentCourses = new String[MAX_STUDENTS];
    static String[] yearLevels = new String[MAX_STUDENTS];
    static String[] sections = new String[MAX_STUDENTS];

    // Subject and grade records
    static String[] subjects = new String[MAX_SUBJECTS];
    static double[][] grades =
            new double[MAX_STUDENTS][MAX_SUBJECTS];

    static boolean[][] gradeRecorded =
            new boolean[MAX_STUDENTS][MAX_SUBJECTS];

    static int studentCount = 0;
    static int subjectCount = 0;

    public static void main(String[] args) {

        boolean running = true;

        while (running) {

            displayMenu();

            int choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    registerStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    addSubject();
                    break;

                case 5:
                    recordGrades();
                    break;

                case 6:
                    displayGrades();
                    break;

                case 0:
                    running = false;
                    System.out.println("Program terminated.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        input.close();
    }

    // Displays the main menu.
    static void displayMenu() {

        System.out.println("\n====================================");
        System.out.println(" STUDENT ACADEMIC MANAGEMENT SYSTEM");
        System.out.println("====================================");
        System.out.println("1. Register Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Add Subject");
        System.out.println("5. Record Grades");
        System.out.println("6. Display Grades and Academic Standing");
        System.out.println("0. Exit");
        System.out.println("====================================");
    }

    // Registers a new student.
    static void registerStudent() {

        if (studentCount >= MAX_STUDENTS) {
            System.out.println("Student capacity reached.");
            return;
        }

        System.out.println("\n--- STUDENT REGISTRATION FORM ---");

        String id = readText("Student ID: ");

        if (findStudent(id) != -1) {
            System.out.println("Student ID already exists.");
            return;
        }

        String name = readText("Full Name: ");
        String birthDate = readText("Birth Date (YYYY-MM-DD): ");
        String gender = readText("Gender: ");
        String contact = readText("Contact Number: ");
        String email = readText("Email Address: ");
        String address = readText("Complete Address: ");

        System.out.println("\n--- ACADEMIC INFORMATION ---");

        String course = readText("Course: ");
        String yearLevel = readText("Year Level: ");
        String section = readText("Section: ");

        // Store personal information.
        studentIDs[studentCount] = id;
        studentNames[studentCount] = name;
        birthDates[studentCount] = birthDate;
        genders[studentCount] = gender;
        contactNumbers[studentCount] = contact;
        emails[studentCount] = email;
        addresses[studentCount] = address;

        // Store academic information.
        studentCourses[studentCount] = course;
        yearLevels[studentCount] = yearLevel;
        sections[studentCount] = section;

        studentCount++;

        System.out.println("\nStudent registered successfully!");
    }

    // Displays all registered students.
    static void displayStudents() {

        if (studentCount == 0) {
            System.out.println("No students registered.");
            return;
        }

        System.out.println("\n--- REGISTERED STUDENTS ---");

        for (int i = 0; i < studentCount; i++) {

            System.out.println("\nStudent ID: " + studentIDs[i]);
            System.out.println("Name: " + studentNames[i]);
            System.out.println("Course: " + studentCourses[i]);
            System.out.println("Year Level: " + yearLevels[i]);
            System.out.println("Section: " + sections[i]);
        }
    }

    // Searches for a student using their ID.
    static void searchStudent() {

        if (studentCount == 0) {
            System.out.println("No students registered.");
            return;
        }

        String id = readText("Enter Student ID: ");

        int index = findStudent(id);

        if (index == -1) {
            System.out.println("Student not found.");
        } else {
            displayStudentDetails(index);
        }
    }

    // Displays the complete information of one student.
    static void displayStudentDetails(int index) {

        System.out.println("\n--- STUDENT INFORMATION ---");

        System.out.println("Student ID: " + studentIDs[index]);
        System.out.println("Full Name: " + studentNames[index]);
        System.out.println("Birth Date: " + birthDates[index]);
        System.out.println("Gender: " + genders[index]);
        System.out.println("Contact Number: " + contactNumbers[index]);
        System.out.println("Email Address: " + emails[index]);
        System.out.println("Address: " + addresses[index]);

        System.out.println("\n--- ACADEMIC INFORMATION ---");

        System.out.println("Course: " + studentCourses[index]);
        System.out.println("Year Level: " + yearLevels[index]);
        System.out.println("Section: " + sections[index]);
    }

    // Returns the student's array index.
    // Returns -1 if the student does not exist.
    static int findStudent(String id) {

        for (int i = 0; i < studentCount; i++) {

            if (studentIDs[i].equalsIgnoreCase(id)) {
                return i;
            }
        }

        return -1;
    }

    // Adds a subject to the system.
    static void addSubject() {

        if (subjectCount >= MAX_SUBJECTS) {
            System.out.println("Subject capacity reached.");
            return;
        }

        String subject = readText("Enter subject name: ");

        // Prevent duplicate subject names. (Debuggers/Victimes are great)
        for (int i = 0; i < subjectCount; i++) {

            if (subjects[i].equalsIgnoreCase(subject)) {
                System.out.println("Subject already exists.");
                return;
            }
        }

        subjects[subjectCount] = subject;
        subjectCount++;

        System.out.println("Subject added successfully.");
    }

    // Records or updates a student's grade.
    static void recordGrades() {

        if (studentCount == 0) {
            System.out.println("No students registered.");
            return;
        }

        if (subjectCount == 0) {
            System.out.println("No subjects registered.");
            return;
        }

        String id = readText("Enter Student ID: ");

        int index = findStudent(id);

        if (index == -1) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("\n--- AVAILABLE SUBJECTS ---");

        for (int i = 0; i < subjectCount; i++) {
            System.out.println((i + 1) + ". " + subjects[i]);
        }

        int subjectChoice = readInt("Select subject number: ");

        if (subjectChoice < 1 || subjectChoice > subjectCount) {
            System.out.println("Invalid subject.");
            return;
        }

        int subjectIndex = subjectChoice - 1;

        double grade = readDouble("Enter grade (0-100): ");

        if (grade < 0 || grade > 100) {
            System.out.println("Invalid grade. Enter 0 to 100.");
            return;
        }

        grades[index][subjectIndex] = grade;
        gradeRecorded[index][subjectIndex] = true;

        System.out.println("Grade recorded successfully.");
    }

    // Displays grades, average, and academic standing.
    static void displayGrades() {

        if (studentCount == 0) {
            System.out.println("No students registered.");
            return;
        }

        if (subjectCount == 0) {
            System.out.println("No subjects registered.");
            return;
        }

        String id = readText("Enter Student ID: ");

        int index = findStudent(id);

        if (index == -1) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("\n====================================");
        System.out.println("       STUDENT GRADE DISPLAY");
        System.out.println("====================================");

        System.out.println("Student ID: " + studentIDs[index]);
        System.out.println("Name: " + studentNames[index]);
        System.out.println("Course: " + studentCourses[index]);
        System.out.println("Year Level: " + yearLevels[index]);
        System.out.println("Section: " + sections[index]);

        System.out.println("\n--- SUBJECT GRADES ---");

        int recordedCount = 0;

        for (int i = 0; i < subjectCount; i++) {

            System.out.print(subjects[i] + ": ");

            if (gradeRecorded[index][i]) {

                System.out.printf("%.2f%n", grades[index][i]);
                recordedCount++;

            } else {

                System.out.println("Not yet recorded");
            }
        }

        System.out.println("------------------------------------");

        if (recordedCount == 0) {

            System.out.println("Average: Not yet available");
            System.out.println("Academic Standing: No grades recorded");

            return;
        }

        double average = calculateAverage(index);

        System.out.printf("Average: %.2f%n", average);

        if (recordedCount < subjectCount) {

            System.out.println(
                    "Grade Status: Incomplete (" +
                            recordedCount + " of " +
                            subjectCount + " subjects recorded)"
            );

            System.out.println(
                    "Academic Standing: Pending"
            );

        } else {

            System.out.println("Grade Status: Complete");

            if (average >= 75) {

                System.out.println(
                        "Academic Standing: Passed"
                );

            } else {

                System.out.println(
                        "Academic Standing: Failed"
                );
            }
        }

        System.out.println("====================================");
    }

    // Calculates the average of recorded grades.
    static double calculateAverage(int index) {

        double total = 0;
        int count = 0;

        for (int i = 0; i < subjectCount; i++) {

            if (gradeRecorded[index][i]) {
                total += grades[index][i];
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }

        return total / count;
    }

    // Reads a non-empty text input.
    static String readText(String message) {

        while (true) {

            System.out.print(message);

            String value = input.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("This field cannot be empty.");
        }
    }

    // Reads an integer and handles invalid input.
    static int readInt(String message) {

        while (true) {

            System.out.print(message);

            try {

                return Integer.parseInt(input.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid integer.");
            }
        }
    }

    // Reads a decimal number and handles invalid input.
    static double readDouble(String message) {

        while (true) {

            System.out.print(message);

            try {

                double value = Double.parseDouble(input.nextLine().trim());

                if (Double.isFinite(value)) {
                    return value;
                }

                System.out.println("Please enter a valid number.");

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");
            }
        }
        }
        }