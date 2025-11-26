package sample.xxx;

import java.io.IOException;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class VhodAdmin {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button emploeeauthSignInButton;

    @FXML
    private TextField employeelogin_field;

    @FXML
    private PasswordField employeepassword_field;

    @FXML
    void initialize() {
        emploeeauthSignInButton.setOnAction(event -> {
            String loginText = employeelogin_field.getText().trim();
            String loginPassword = employeepassword_field.getText().trim();

            if (!loginText.equals("") || !loginPassword.equals(""))
                loginEmployee(loginText, loginPassword);
            else
                System.out.println("error");
        });
    }
    private void loginEmployee(String loginText, String loginPassword) {
        DatabaseHandler2 dbHandler = new DatabaseHandler2();
        Employee employee = new Employee();
        employee.setEmployeename(loginText);
        employee.setEmployeepassword(loginPassword);
        ResultSet result = dbHandler.getEmployee(employee);

        int counter = 0;

        while (true){
            try {
                if (!result.next()) break;
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            counter++;

        }
        if (counter >= 1){
            emploeeauthSignInButton.getScene().getWindow().hide();

            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getResource("app.fxml"));

            try {
                loader.load();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Parent root = loader.getRoot();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.showAndWait();
        }
    }
}
