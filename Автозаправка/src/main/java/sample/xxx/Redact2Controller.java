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

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Redact2Controller extends DatabaseHandler{

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextField age_field;

    @FXML
    private Button gotovoButton;

    @FXML
    private TextField login_field;

    @FXML
    private Button nazadButton;

    @FXML
    private PasswordField password_field;

    @FXML
    private TextField phone_number_field;

    @FXML
    void initialize() {
        gotovoButton.setOnAction(event ->{
            change();
            gotovoButton.getScene().getWindow().hide();
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getResource("redact.fxml"));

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
    }


    private void change (){
        gotovoButton.getScene().getWindow().hide();
        String name = login_field.getText();
        String password = password_field.getText();
        String phone_number = phone_number_field.getText();
        String age = age_field.getText();

        String query1 = "UPDATE users SET name = ? WHERE is_online = ?";
        try {
            PreparedStatement prSt = getDbConnection().prepareStatement(query1);
            prSt.setString(1, name);
            prSt.setBoolean(2, true);
            prSt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        String query2 = "UPDATE users SET password = ? WHERE is_online = ?";
        try {
            PreparedStatement prSt = getDbConnection().prepareStatement(query2);
            prSt.setString(1, password);
            prSt.setBoolean(2, true);
            prSt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        String query3 = "UPDATE users SET phone_number = ? WHERE is_online = ?";
        try {
            PreparedStatement prSt = getDbConnection().prepareStatement(query3);
            prSt.setString(1, phone_number);
            prSt.setBoolean(2, true);
            prSt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        String query4 = "UPDATE users SET age = ? WHERE is_online = ?";
        try {
            PreparedStatement prSt = getDbConnection().prepareStatement(query4);
            prSt.setString(1, age);
            prSt.setBoolean(2, true);
            prSt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
