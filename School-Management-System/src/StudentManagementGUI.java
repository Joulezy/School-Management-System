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

    //Coloring
    private final String backgroundColor = "#101820";
    private final String accentColor = "#C5A059";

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
            message.setText(
                    "Authentication will be connected next."
            );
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

    // REGISTRATION PAGE
    private void showRegistrationPage() {

        Label title = new Label("STUDENT REGISTRATION");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 26));
        title.setTextFill(Color.web(accentColor));

        TextField schoolIdField = new TextField();
        schoolIdField.setPromptText("School ID");

        TextField nameField = new TextField();
        nameField.setPromptText("Full Name");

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
            message.setText(
                    "Registration will be connected to account storage next."
            );
        });

        loginLink.setOnAction(event -> showLoginPage());

        VBox layout = new VBox(
                12,
                title,
                schoolIdField,
                nameField,
                emailField,
                passwordField,
                confirmPasswordField,
                registerButton,
                message,
                loginLink
        );

        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));
        layout.setStyle("-fx-background-color: " + backgroundColor);

        Scene scene = new Scene(layout, 900, 600);

        stage.setScene(scene);
        stage.centerOnScreen();
    }

    // REUSABLE BUTTON
    private Button createButton(String text) {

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

    public static void main(String[] args) {
        launch(args);
    }
}