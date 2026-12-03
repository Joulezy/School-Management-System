//This class handles the GUI
import java.time.LocalDate;
//Importing javafx (There's so much BS)
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

//Declaring Class
public class StudentManagementGUI extends Application {

    //Stage
    private Stage stage;

    //Account Storage and Authorization Services connection
    private final AccountStorage accountStorage = new AccountStorage();
    private final AuthorizationService authorizationService =
            new AuthorizationService(accountStorage);

    //Coloring
    private final String backgroundColor = "#101820";
    private final String accentColor = "#C5A059";

    //Sidebar Button Style
    private final String sidebarDefaultStyle =
            "-fx-background-color: transparent;" +
                    "-fx-text-fill: white;" +
                    "-fx-font-size: 14px;" +
                    "-fx-cursor: hand;";

    private final String sidebarSelectedStyle =
            "-fx-background-color: #35434D;" +
                    "-fx-text-fill: #C5A059;" +
                    "-fx-font-size: 14px;" +
                    "-fx-font-weight: bold;" +
                    "-fx-cursor: hand;";

    private void updateSidebarSelection(
            Button selectedButton,
            Button... buttons
    ) {
        for (Button button : buttons) {
            boolean selected = (button == selectedButton);

            button.getProperties().put("selected", selected);

            button.setStyle(
                    selected ? sidebarSelectedStyle : sidebarDefaultStyle
            );
        }
    }

    //Registration Birthdate
    private void updateDays(
            ComboBox<Integer> yearBox,
            ComboBox<String> monthBox,
            ComboBox<Integer> dayBox
    ) {

        Integer year = yearBox.getValue();
        String month = monthBox.getValue();

        if (year == null || month == null) {
            return;
        }

        int monthNumber = monthBox.getItems().indexOf(month) + 1;

        int daysInMonth = java.time.YearMonth
                .of(year, monthNumber)
                .lengthOfMonth();

        dayBox.getItems().clear();

        for (int day = 1; day <= daysInMonth; day++) {
            dayBox.getItems().add(day);
        }
    }


    //Start!
    @Override
    public void start(Stage stage) {

        this.stage = stage;

        stage.setTitle("School Management System");

        showLoginPage();

        stage.show();
    }

    // LOGIN PAGE
    private void showLoginPage() {

        Label title = new Label("SCHOOL PORTAL");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        title.setTextFill(Color.web(accentColor));

        Label subtitle = new Label("Sign in to continue");
        subtitle.setTextFill(Color.LIGHTGRAY);

        TextField schoolIdField = new TextField();
        schoolIdField.setPromptText("School ID");
        schoolIdField.setMaxWidth(300);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(300);

        Button loginButton = createButton("LOGIN");

        Hyperlink registerLink = new Hyperlink(
                "New student? Create an account"
        );
        Label message = new Label();
        message.setTextFill(Color.web("#FF7777"));
        loginButton.setOnAction(event -> {
            String schoolId = schoolIdField.getText().trim();
            String password = passwordField.getText();

            User user = authorizationService.login(schoolId, password);

            if (user == null) {
                message.setText("Invalid School ID or password.");
                return;
            }

            //Took me some time
            //Student Interface
            if (user.getRole() == User.Role.STUDENT) {
                StudentDashboard.show(stage, user, this);
            }

            //Teacher Interface
            /*if (user.getRole() == User.Role.STUDENT) {
                StudentDashboard.show(stage, user);
            }*/
        });


        registerLink.setOnAction(event -> showRegistrationPage());

        VBox layout = new VBox(
                15,
                title,
                subtitle,
                schoolIdField,
                passwordField,
                loginButton,
                message,
                registerLink
        );

        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(40));
        layout.setStyle("-fx-background-color: " + backgroundColor);

        Scene scene = new Scene(layout, 900, 600);

        stage.setScene(scene);
        stage.centerOnScreen();
    }

    // Returns the user to the login page
    public void logout() {
        showLoginPage();
    }

    // REGISTRATION PAGE
    private void showRegistrationPage() {

        TextField schoolIdField = new TextField();
        schoolIdField.setPromptText("School ID");

        TextField firstNameField = new TextField();
        firstNameField.setPromptText("First Name");

        TextField middleNameField = new TextField();
        middleNameField.setPromptText("Middle Name");

        TextField lastNameField = new TextField();
        lastNameField.setPromptText("Last Name");

        TextField extensionNameField = new TextField();
        extensionNameField.setPromptText("Extension Name");

        ComboBox<Integer> yearBox = new ComboBox<>();
        ComboBox<String> monthBox = new ComboBox<>();
        ComboBox<Integer> dayBox = new ComboBox<>();
            //For Date
            int currentYear = java.time.Year.now().getValue();

            for (int year = 2013; year >= 1964; year--) {
                yearBox.getItems().add(year);
            }
            monthBox.getItems().addAll(
                    "January", "February", "March",
                    "April", "May", "June",
                    "July", "August", "September",
                    "October", "November", "December"
            );
            for (int day = 1; day <= 31; day++) {
                dayBox.getItems().add(day);
            }

        yearBox.setOnAction(event ->
                updateDays(yearBox, monthBox, dayBox));

        monthBox.setOnAction(event ->
                updateDays(yearBox, monthBox, dayBox));

        TextField emailField = new TextField();
        emailField.setPromptText("Email Address");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Create Password");

        PasswordField confirmPasswordField = new PasswordField();
        confirmPasswordField.setPromptText("Confirm Password");

        Button registerButton = createButton("REGISTER");

        Hyperlink loginLink = new Hyperlink(
                "Already have an account? Login"
        );

        Label message = new Label();
        message.setWrapText(true);
        message.setTextFill(Color.web("#FF7777"));

        registerButton.setOnAction(event -> {
            String schoolId = schoolIdField.getText().trim();

            String firstName = firstNameField.getText().trim();
            String middleName = middleNameField.getText().trim();
            String lastName = lastNameField.getText().trim();

            String email = emailField.getText().trim();

            Integer birthYear = yearBox.getValue();
            String birthMonth = monthBox.getValue();
            Integer birthDay = dayBox.getValue();

            String password = passwordField.getText();
            String confirmPassword = confirmPasswordField.getText();

            // Birth Date Validation
            if (birthYear == null ||
                    birthMonth == null ||
                    birthDay == null) {

                message.setText("Please select your complete birth date.");
                return;
            }

            LocalDate birthDate;

            try {
                int monthNumber = monthBox.getItems().indexOf(birthMonth) + 1;

                birthDate = LocalDate.of(
                        birthYear,
                        monthNumber,
                        birthDay
                );

            } catch (java.time.DateTimeException e) {
                message.setText("Please select a valid birth date.");
                return;
            }

            if (!password.equals(confirmPassword)) {
                message.setText("Passwords do not match.");
                return;
            }

            boolean registered = authorizationService.registerStudent(
                    schoolId,
                    firstName,
                    middleName,
                    lastName,
                    extensionNameField.getText().trim(),
                    birthDate,
                    email,
                    password
            );

            if (registered) {
                message.setText("Registration successful! You can now log in.");
                message.setTextFill(Color.LIGHTGREEN);
            } else {
                message.setText(
                        "Registration failed. Check that all fields are filled, " +
                                "your password has at least 8 characters, and your School ID is not already registered."
                );
            }
        });

        loginLink.setOnAction(event -> showLoginPage());

        // Main Layout
        BorderPane root = new BorderPane();

        // Main Content
        VBox mainContent = new VBox(15);
        mainContent.setPadding(new Insets(25));
        mainContent.setStyle("-fx-background-color: #F7F7F7;");

        // Header
        HBox header = new HBox();
        header.setPadding(new Insets(12, 25, 12, 25));
        header.setAlignment(Pos.CENTER_LEFT);
        header.setStyle("-fx-background-color: #B20E08;");

        Label portalTitle = new Label("Registration Portal");
        portalTitle.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        portalTitle.setTextFill(Color.WHITE);

        header.getChildren().add(portalTitle);

        // Sidebar
        VBox sidebar = new VBox(20);
        sidebar.setPadding(new Insets(25));
        sidebar.setPrefWidth(210);
        sidebar.setStyle("-fx-background-color: #202B33;");
        Label sidebarTitle = new Label("System");
        sidebarTitle.setTextFill(Color.WHITE);
        sidebarTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        Button homeButton = createSidebarButton("Home", false);
        Button registrationButton = createSidebarButton("Registration ", true);
        Button enrollmentButton = createSidebarButton("Enrollment Procedure", false);

        homeButton.setOnAction(event -> {
            updateSidebarSelection(
                    homeButton,
                    homeButton,
                    registrationButton,
                    enrollmentButton
            );
        });

        registrationButton.setOnAction(event -> {
            updateSidebarSelection(
                    registrationButton,
                    homeButton,
                    registrationButton,
                    enrollmentButton
            );
        });

        enrollmentButton.setOnAction(event -> {
            updateSidebarSelection(
                    enrollmentButton,
                    homeButton,
                    registrationButton,
                    enrollmentButton
            );
        });

        sidebar.getChildren().addAll(
                sidebarTitle,
                homeButton,
                registrationButton,
                enrollmentButton
        );

        //Registration
        Label pageTitle = new Label("Registration");
        pageTitle.setFont(Font.font("Arial", FontWeight.BOLD, 26));
        pageTitle.setTextFill(Color.web("#252525"));

        Label pageSubtitle = new Label("Fill-up registration form");
        pageSubtitle.setFont(Font.font("Arial", 12));
        pageSubtitle.setTextFill(Color.GRAY);

        mainContent.getChildren().addAll(
                pageTitle,
                pageSubtitle
        );
        //Personal Infor
        Label personalInfoTitle = new Label("Personal Information");
        personalInfoTitle.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        personalInfoTitle.setTextFill(Color.web("#252525"));

        //Gridpane
        GridPane personalInfoGrid = new GridPane();

        personalInfoGrid.setHgap(20);
        personalInfoGrid.setVgap(15);

        //Vboxes
        //Name columns
        double[] columnWidths = {40, 20, 20, 20};

        for (double width : columnWidths) {
            ColumnConstraints column = new ColumnConstraints();

            column.setPercentWidth(width);
            column.setHgrow(Priority.ALWAYS);

            personalInfoGrid.getColumnConstraints().add(column);
        }

        //Name fields
        VBox firstNameBox = new VBox(5,
                new Label("First Name"),
                firstNameField
        );

        VBox middleNameBox = new VBox(5,
                new Label("Middle Name"),
                middleNameField
        );

        VBox lastNameBox = new VBox(5,
                new Label("Last Name"),
                lastNameField
        );

        VBox extensionNameBox = new VBox(5,
                new Label("Extension Name"),
                extensionNameField
        );

        //Birthdate Label
        Label birthDateTitle = new Label("Birth Date");
        birthDateTitle.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        birthDateTitle.setTextFill(Color.web("#252525"));

        //Birthdate fields
        VBox yearBoxContainer = new VBox(5,
                new Label("Year"),
                yearBox
        );

        VBox monthBoxContainer = new VBox(5,
                new Label("Month"),
                monthBox
        );

        VBox dayBoxContainer = new VBox(5,
                new Label("Day"),
                dayBox
        );

        // Other information
        VBox schoolIdBox = new VBox(5,
                new Label("School ID"),
                schoolIdField
        );

        VBox emailBox = new VBox(5,
                new Label("Email Address"),
                emailField
        );

        //Add fields to the grid
        personalInfoGrid.add(firstNameBox, 0, 0);
        personalInfoGrid.add(middleNameBox, 1, 0);
        personalInfoGrid.add(lastNameBox, 2, 0);
        personalInfoGrid.add(extensionNameBox, 3, 0);

        //Birth Date heading
        personalInfoGrid.add(birthDateTitle, 0, 1, 4, 1);

        //Birth Date dropdowns
        personalInfoGrid.add(yearBoxContainer, 0, 2);
        personalInfoGrid.add(monthBoxContainer, 1, 2);
        personalInfoGrid.add(dayBoxContainer, 2, 2);

        //Other information
        personalInfoGrid.add(schoolIdBox, 0, 3);
        personalInfoGrid.add(emailBox, 1, 3, 2, 1);

        //Resize fields
        TextField[] textFields = {
                firstNameField,
                middleNameField,
                lastNameField,
                extensionNameField,
                schoolIdField,
                emailField
        };

        for (TextField field : textFields) {
            field.setPrefHeight(35);
            field.setMaxWidth(Double.MAX_VALUE);
        }

        ComboBox<?>[] dateBoxes = {
                yearBox,
                monthBox,
                dayBox
        };

        for (ComboBox<?> box : dateBoxes) {
            box.setPrefHeight(35);
            box.setMaxWidth(Double.MAX_VALUE);
        }

        //Personal Info Grid
        mainContent.getChildren().addAll(
                personalInfoTitle,
                personalInfoGrid
        );

        //Account Security
        Label securityTitle = new Label("Account Security");
        securityTitle.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        securityTitle.setTextFill(Color.web("#252525"));

        GridPane securityGrid = new GridPane();

        securityGrid.setHgap(20);
        securityGrid.setVgap(15);

        VBox passwordBox = new VBox(5,
                new Label("Create Password"),
                passwordField
        );

        VBox confirmPasswordBox = new VBox(5,
                new Label("Confirm Password"),
                confirmPasswordField
        );

        securityGrid.add(passwordBox, 0, 0);
        securityGrid.add(confirmPasswordBox, 1, 0);

        GridPane.setHgrow(passwordBox, Priority.ALWAYS);
        GridPane.setHgrow(confirmPasswordBox, Priority.ALWAYS);

        passwordField.setPrefHeight(35);
        confirmPasswordField.setPrefHeight(35);

        passwordField.setMaxWidth(Double.MAX_VALUE);
        confirmPasswordField.setMaxWidth(Double.MAX_VALUE);

        mainContent.getChildren().addAll(
                securityTitle,
                securityGrid
        );

        //Register Button
        mainContent.getChildren().addAll(
                registerButton,
                message,
                loginLink
        );

        // Assemble
        root.setTop(header);
        root.setLeft(sidebar);
        root.setCenter(mainContent);

        Scene scene = new Scene(root, 1100, 700);

        stage.setScene(scene);
        stage.centerOnScreen();
    }

        // REUSABLE BUTTON
        private Button createButton (String text){

            Button button = new Button(text);

            button.setPrefWidth(300);
            button.setPrefHeight(40);

            button.setStyle(
                    "-fx-background-color: " + accentColor + ";" +
                            "-fx-text-fill: #101820;" +
                            "-fx-font-weight: bold;" +
                            "-fx-cursor: hand;"
            );

            return button;
        }

    //REUSABLE SIDEBAR BUTTON
    private Button createSidebarButton(String text, boolean selected) {

        Button button = new Button(text);

        button.setPrefWidth(160);
        button.setPrefHeight(40);
        button.setAlignment(Pos.CENTER_LEFT);


        button.setStyle(
                selected ? sidebarSelectedStyle : sidebarDefaultStyle
        );

        // Tracks whether this button is selected
        button.getProperties().put("selected", selected);

        button.setOnMouseEntered(event ->
                button.setStyle(
                        "-fx-background-color: #35434D;" +
                                "-fx-text-fill: #C5A059;" +
                                "-fx-font-size: 14px;" +
                                "-fx-font-weight: bold;" +
                                "-fx-cursor: hand;"
                )
        );

        button.setOnMouseExited(event -> {
            boolean isSelected =
                    (boolean) button.getProperties().get("selected");

            button.setStyle(
                    isSelected ? sidebarSelectedStyle : sidebarDefaultStyle
            );
        });
        return button;
        }


        public static void main (String[]args){
            launch(args);
        }
}