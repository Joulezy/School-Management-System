//This class handles the Student Interface after logging in.
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import java.time.format.DateTimeFormatter;
//For the tables in Grades page section!, I hate learning through youtube
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;

public class StudentDashboard {

    //Handles student page navigation
    private static void displayPage(VBox content, String page, User user) {

        content.getChildren().clear();

        switch (page) {

            case "Dashboard":
                showDashboardContent(content, user);
                break;

            case "Grades":
                showGradesContent(content, user);
                break;

            case "Evaluation":
            case "Teacher Evaluation":
            case "Enrollment History":
            case "Subjects":
            case "Accountabilities":

                Label pageTitle = new Label(page);
                pageTitle.setFont(Font.font("Arial", FontWeight.BOLD, 24));
                pageTitle.setTextFill(Color.WHITE);

                content.getChildren().add(pageTitle);
                break;
        }
    }

    //Displays the student dashboard overview
    private static void showDashboardContent(VBox content, User user) {

        Label welcome = new Label("Welcome back, " + user.getFullName() + "!");
        welcome.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        welcome.setTextFill(Color.WHITE);

        Label description = new Label(
                "Here's an overview of your student account."
        );
        description.setTextFill(Color.LIGHTGRAY);

        //Student Information
        Label studentInfoTitle = new Label("STUDENT INFORMATION");
        studentInfoTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        studentInfoTitle.setTextFill(Color.web("#C5A059"));

        Label name = new Label("Full Name: " + user.getFullName());
        Label firstName = new Label("First Name: " + user.getFirstName());
        Label lastName = new Label("Last Name: " + user.getLastName());
        Label schoolId = new Label("School ID: " + user.getSchoolId());
        Label email = new Label("Email: " + user.getEmail());

        String middle = user.getMiddleName();
        String extension = user.getExtensionName();

        Label middleName = new Label(
                "Middle Name: " +
                        (middle == null || middle.isBlank() ? "—" : middle)
        );

        Label extensionName = new Label(
                "Extension Name: " +
                        (extension == null || extension.isBlank() ? "—" : extension)
        );

        Label birthDate = new Label(
                "Birth Date: " +
                        (user.getBirthDate() == null
                                ? "—"
                                : user.getBirthDate().format(
                                DateTimeFormatter.ofPattern("MMMM d, yyyy")
                        ))
        );

        for (Label label : new Label[]{
                name,
                firstName,
                middleName,
                lastName,
                extensionName,
                birthDate,
                schoolId,
                email
        }) {
            label.setTextFill(Color.LIGHTGRAY);
            label.setFont(Font.font("Arial", 14));
        }

            VBox studentInfo = new VBox(
                    12,
                    studentInfoTitle,
                    name,
                    firstName,
                    middleName,
                    lastName,
                    extensionName,
                    birthDate,
                    schoolId,
                    email
            );

        studentInfo.setPadding(new Insets(20));
        studentInfo.setStyle(
                "-fx-background-color: #18232D;" +
                        "-fx-background-radius: 8;"
        );

        //Academic Overview
        Label overviewTitle = new Label("ACADEMIC OVERVIEW");
        overviewTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        overviewTitle.setTextFill(Color.web("#C5A059"));

        HBox overviewCards = new HBox(15);

        overviewCards.getChildren().addAll(
                createInfoCard("ENROLLED SUBJECTS", "Not recorded"),
                createInfoCard("CURRENT GPA", "Not available"),
                createInfoCard("ACADEMIC STANDING", "Pending")
        );

        //Display
        content.getChildren().addAll(
                welcome,
                description,
                studentInfo,
                overviewTitle,
                overviewCards
        );
    }

    //Displays the student's grades
    private static void showGradesContent(VBox content, User user) {

        Label title = new Label("ACADEMIC GRADES");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        title.setTextFill(Color.WHITE);

        Label description = new Label(
                "View your academic performance and recorded grades."
        );
        description.setTextFill(Color.LIGHTGRAY);

        //Grades Container
        VBox gradesContainer = new VBox(15);
        gradesContainer.setPadding(new Insets(20));

        gradesContainer.setStyle(
                "-fx-background-color: #18232D;" +
                        "-fx-background-radius: 8;"
        );

        //Grades Table
        TableView<Grades> gradesTable = new TableView<>();

        TableColumn<Grades, String> subjectColumn = new TableColumn<>("Subject");
        subjectColumn.setCellValueFactory(
                new PropertyValueFactory<>("subjectName")
        );

        TableColumn<Grades, Double> prelimColumn = new TableColumn<>("Prelim");
        prelimColumn.setCellValueFactory(
                new PropertyValueFactory<>("prelim")
        );

        TableColumn<Grades, Double> midtermColumn = new TableColumn<>("Midterm");
        midtermColumn.setCellValueFactory(new PropertyValueFactory<>("midterm"));

        TableColumn<Grades, Double> midtermAverageColumn = new TableColumn<>("Midterm Average");
        midtermAverageColumn.setCellValueFactory(new PropertyValueFactory<>("midtermAverage"));

        TableColumn<Grades, Double> semiFinalColumn = new TableColumn<>("Semi-Final");
        semiFinalColumn.setCellValueFactory(new PropertyValueFactory<>("semiFinal"));

        TableColumn<Grades, Double> finalColumn = new TableColumn<>("Final");
        finalColumn.setCellValueFactory(new PropertyValueFactory<>("finalGrade"));

        TableColumn<Grades, Double> finalAverageColumn = new TableColumn<>("Final Average");
        finalAverageColumn.setCellValueFactory(new PropertyValueFactory<>("finalAverage"));

        TableColumn<Grades, Double> overallColumn = new TableColumn<>("Overall Grade");
        overallColumn.setCellValueFactory(new PropertyValueFactory<>("overallGrade"));

        gradesContainer.getChildren().clear();
        gradesContainer.getChildren().add(gradesTable);
        gradesTable.setPrefHeight(400);

        //Declares Columns
        gradesTable.getColumns().addAll(
                subjectColumn,
                prelimColumn,
                midtermColumn,
                midtermAverageColumn,
                semiFinalColumn,
                finalColumn,
                finalAverageColumn,
                overallColumn
        );

        //null and empty into em-dashes using reusable cell factory
        prelimColumn.setCellFactory(column -> createGradeCell());
        midtermColumn.setCellFactory(column -> createGradeCell());
        midtermAverageColumn.setCellFactory(column -> createGradeCell());
        semiFinalColumn.setCellFactory(column -> createGradeCell());
        finalColumn.setCellFactory(column -> createGradeCell());
        finalAverageColumn.setCellFactory(column -> createGradeCell());
        overallColumn.setCellFactory(column -> createGradeCell());

        //temp
        ObservableList<Grades> gradeRecords =
                FXCollections.observableArrayList();

        Grades sample = new Grades("CC101", "Introduction to Computing");

        sample.setPrelim(85.0);
        sample.setMidterm(90.0);
        sample.setSemiFinal(null);
        sample.setFinalGrade(null);

        gradeRecords.add(sample);

        gradesTable.setItems(gradeRecords);

        //Display
        content.getChildren().addAll(
                title,
                description,
                gradesContainer
        );
    }

    //turning null into em dashes (-)
    private static TableCell<Grades, Double> createGradeCell() {

        return new TableCell<>() {

            @Override
            protected void updateItem(Double grade, boolean empty) {
                super.updateItem(grade, empty);

                if (empty || grade == null) {
                    setText("—");
                } else {
                    setText(String.format("%.2f", grade));
                }
            }
        };
    }

    //Card Generator (By yours truly)
    private static VBox createInfoCard(String title, String value) {

        Label cardTitle = new Label(title);
        cardTitle.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        cardTitle.setTextFill(Color.web("#C5A059"));

        Label cardValue = new Label(value);
        cardValue.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        cardValue.setTextFill(Color.WHITE);

        VBox card = new VBox(15, cardTitle, cardValue);

        card.setPadding(new Insets(20));
        card.setPrefWidth(200);
        card.setMinHeight(110);

        card.setStyle(
                "-fx-background-color: #18232D;" +
                        "-fx-background-radius: 8;"
        );
        return card;
    }

    public static void show(
            Stage stage,
            User user,
            StudentManagementGUI application
    ){
        //Main layout
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #101820");

        //Header
        Label title = new Label ("HCDC STUDENT PORTAL");
        Label studentName = new Label ("Welcome, " + user.getFullName());
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        title.setTextFill(Color.web("#C5A059"));

        //Student Name
        VBox header = new VBox (8, title, studentName);
        header.setPadding(new Insets(20));
        header.setStyle("-fx-background-color: #18232D;");
        studentName.setFont(Font.font("Arial", 14));
        studentName.setTextFill(Color.LIGHTGRAY);

        //Main Content area
        VBox content = new VBox(20);
        content.setPadding(new Insets(30));

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle(
                "-fx-background: #101820;" +
                        "-fx-background-color: #101820;"
        );

        // Navigation sidebar
        VBox sidebar = new VBox(10);
        sidebar.setPadding(new Insets(20));
        sidebar.setStyle("-fx-background-color: #18232D;");
        sidebar.setPrefWidth(230);

        //Declaring content
        String[] pages = {
                "Dashboard",
                "Grades",
                "Evaluation",
                "Teacher Evaluation",
                "Enrollment History",
                "Subjects",
                "Accountabilities",
        };

        for (String page : pages) {
            Button button = new Button(page);

            button.setMaxWidth(Double.MAX_VALUE);
            button.setPrefHeight(40);

            button.setStyle(
                    "-fx-background-color: #263440;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-weight: bold;" +
                            "-fx-cursor: hand;"
            );
            button.setOnAction(event -> {
                displayPage(content, page, user);
            });
            sidebar.getChildren().add(button);
        }

        // Logout Button
        Button logoutButton = new Button("LOG OUT");

        logoutButton.setMaxWidth(Double.MAX_VALUE);
        logoutButton.setPrefHeight(40);

        logoutButton.setStyle(
                "-fx-background-color: #8B2525;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-cursor: hand;"
        );

        logoutButton.setOnAction(event -> {
            Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);

            confirmation.setTitle("Log Out");
            confirmation.setHeaderText("Confirm Logout");
            confirmation.setContentText("Are you sure you want to log out?");

            confirmation.showAndWait().ifPresent(response -> {
                if (response == ButtonType.OK) {
                    application.logout();
                }
            });
        });
        sidebar.getChildren().add(logoutButton);

        //Load Dashboard by default
        displayPage(content, "Dashboard", user);

        //Dashboard Assembly
        root.setTop(header);
        root.setLeft(sidebar);
        root.setCenter(scrollPane);

        //Display window
        Scene scene = new Scene (root, 1000, 650);

        stage.setScene(scene);
        stage.setTitle("HCDC Student Portal");
        stage.centerOnScreen();
    }
}

/*
Code Session 1:
December 3, 2027 - December 4, 2027
Start: 9:24 PM
End:
Comments:
1.I refactored so much code, since it went up to 500+ lines, I had to learn encapsulation just for the reusability factor.
    1.1. I had to learn how to successfully encapsulate, and then privatize the class so other packages won't use it.
2. I had to learn how to set root the top left and center.
3. I had to Style as well, such a bummer since I'm a BIT colorblind!!!
    3.1. Showing this off to other people, it turns out, my color pallete seems too regal, as it was composed of mostly gold/yellow, and black comments.
    3.2. I'm fancy, I like it, Limbus Company peam
4. I'm an ass at coding, but a Sucker for dedication
5. It is now 2:13 AM, and I still have a quiz for Intro to Computing later, but the page switch now works!
    5.1. before that, an old for loop I made (I forgot to change it), made a new blank page when the loop occurs, so I js added even more code to the top that has a switch instead.
6. I have now went through 5 whole playlists related to Project Moon.
    6.1. [Limbus Company] Canto X Boss 5 Battle Theme 1 is a banger.
    6.2. Limbus Company OST - Intervallo VII-1 Boss Battle Theme is a banger.
7. For the tables: https://docs.oracle.com/javafx/2/ui_controls/table-view.htm
8. I might probably drink the italian coveve later to stay awake.
    8.1 It's my last batch too, till next year comes!
 */