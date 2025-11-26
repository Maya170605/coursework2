package sample.xxx;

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

public class PolzController {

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
    void initialize() {
        nazadButton.setOnAction(event ->{
            nazadButton.getScene().getWindow().hide();

            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getResource("app.fxml"));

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
        ObservableList<User> UserList = FXCollections.observableArrayList();
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/zzz", "root", "1111");
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT idusers, name, password, phone_number, age, isOnline FROM `users`");

            while (resultSet.next()) {
                int idusers = resultSet.getInt("idusers");
                String name = resultSet.getString("name");
                String password = resultSet.getString("password");
                String phoneNumber = resultSet.getString("phone_number");
                String age = resultSet.getString("age");
                Boolean isOnline = resultSet.getBoolean("isOnline");
                UserList.add(new User(idusers, name, password, phoneNumber, age, isOnline));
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

        columnTable.setItems(UserList);
    }
}
