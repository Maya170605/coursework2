package sample.xxx;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class RedactController extends HelloController{

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TableColumn<User, String> ageTable;

    @FXML
    private TableView<User> columnTable;

    @FXML
    private TableColumn<User, Integer> idcolumnType;

    @FXML
    private TableColumn<User, String> nameTable;

    @FXML
    private Button nazadButton;

    @FXML
    private TableColumn<User, String> passwordTable;

    @FXML
    private TableColumn<User, String> phoneTable;

    @FXML
    private Button redactButton;

    @FXML
    void initialize() {
        nazadButton.setOnAction(event -> openWindow2(event));
        redactButton.setOnAction(event -> openWindow2(event));

        ObservableList<User> userList = FXCollections.observableArrayList();

        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/zzz", "root", "1111");
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT idusers, name, password, phone_number, age, is_online FROM `users` ");

            while (resultSet.next()) {
                int idusers = resultSet.getInt("idusers");
                String name = resultSet.getString("name");
                String password = resultSet.getString("password");
                String phoneNumber = resultSet.getString("phone_number");
                String age = resultSet.getString("age");
                Boolean isOnline = resultSet.getBoolean("is_online");
                if(isOnline == true)
                    userList.add(new User(idusers, name, password, phoneNumber, age, isOnline));
            }

            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        idcolumnType.setCellValueFactory(new PropertyValueFactory<>("idusers"));
        nameTable.setCellValueFactory(new PropertyValueFactory<>("name"));
        passwordTable.setCellValueFactory(new PropertyValueFactory<>("password"));
        phoneTable.setCellValueFactory(new PropertyValueFactory<>("phone_number"));
        ageTable.setCellValueFactory(new PropertyValueFactory<>("age"));
        columnTable.setItems(userList);

    }

    public void openWindow2(ActionEvent event) {
        try {
            String fxmlFile = "";
            if (event.getSource() == nazadButton) {
                nazadButton.getScene().getWindow().hide();
                fxmlFile = "app2.fxml";
            } else if (event.getSource() == redactButton) {
                redactButton.getScene().getWindow().hide();
                fxmlFile = "redact2.fxml";
            }

            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
