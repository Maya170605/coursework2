package sample.xxx;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class SignUpController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextField age_field;

    @FXML
    private TextField login_field;

    @FXML
    private Button nazadButton;

    @FXML
    private PasswordField password_field;

    @FXML
    private TextField phone_number_field;

    @FXML
    private Button signUpButton;

    @FXML
    void initialize() {
        nazadButton.setOnAction(event ->{
            nazadButton.getScene().getWindow().hide();

            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getResource("hello-view.fxml"));

            try {
                loader.load();
            } catch (IOException e) {
                e.printStackTrace();
            }
            Parent root = loader.getRoot();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.showAndWait();
        });

        signUpButton.setOnAction(event -> {

            SignUpNewUser();
        });
    }
    private void SignUpNewUser() {
        DatabaseHandler dbHandler = new DatabaseHandler();

        String name = login_field.getText();
        String password = password_field.getText();
        String phone_number = phone_number_field.getText();
        String age = age_field.getText();
        Boolean isOnline = false;
        int idusers = 0;

        User user = new User(idusers, name, password, phone_number, age, isOnline);

        dbHandler.signUpUser(user);
    }


}
