package StudentFile;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

import java.io.IOException;

public class StudentRecordController {

    // ================= UI COMPONENTS =================

    @FXML
    private TextField nameField;

    @FXML
    private TextField courseField;

    @FXML
    private ComboBox<String> yearBox;

    @FXML
    private Button saveButton;

    @FXML
    private Button clearButton;

    // File handler
    private final StudentFileHandler fileHandler =
            new StudentFileHandler();

    // ================= INITIALIZE =================

    @FXML
    public void initialize() {

        yearBox.getItems().addAll(
                "1st Year",
                "2nd Year",
                "3rd Year",
                "4th Year"
        );

        yearBox.setPromptText("Select year level");
    }

    // ================= SAVE BUTTON =================

    @FXML
    private void saveRecord() {

        String name = nameField.getText().trim();
        String course = courseField.getText().trim();
        String year = yearBox.getValue();

        // Input validation
        if (name.isEmpty() ||
                course.isEmpty() ||
                year == null) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Incomplete Information",
                    "Please fill in all fields before saving."
            );

            return;
        }

        // Create Student object
        Student student = new Student(name, course, year);

        try {

            fileHandler.saveStudent(student);

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Success",
                    "Student record saved successfully!"
            );

            clearFields();

        } catch (IOException ex) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Error",
                    "Error saving file: " + ex.getMessage()
            );
        }
    }

    // ================= CLEAR BUTTON =================

    @FXML
    private void clearFields() {

        nameField.clear();
        courseField.clear();
        yearBox.getSelectionModel().clearSelection();

        nameField.requestFocus();
    }

    // ================= ALERT MESSAGE =================

    private void showAlert(
            Alert.AlertType type,
            String title,
            String message) {

        Alert alert = new Alert(type);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}

