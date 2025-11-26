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
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class FuelController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TableView<Fuel> columnTable;

    @FXML
    private TableColumn<Fuel, Integer> idfuelTable;

    @FXML
    private TextField idfuel_field;

    @FXML
    private Button insertTableButton;

    @FXML
    private Button nazadButton;

    @FXML
    private TableColumn<Fuel, String> priceTable;

    @FXML
    private TextField price_field;

    @FXML
    private TableColumn<Fuel, String> tyopeTable;

    @FXML
    private TextField type_field;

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

        insertTableButton.setOnAction(event -> {

            signUpNewFuel();
        });
        ObservableList<Fuel> FuelList = FXCollections.observableArrayList();
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/zzz", "root", "1111");
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT idfuel, fuelprice, fueltype FROM `fuel`");

            while (resultSet.next()) {
                int idfuel = resultSet.getInt("idfuel");
                String fuelprice = resultSet.getString("fuelprice");
                String fueltype = resultSet.getString("fueltype");
                FuelList.add(new Fuel(idfuel, fuelprice, fueltype));
            }

            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        idfuelTable.setCellValueFactory(new PropertyValueFactory<>("idfuel"));
        priceTable.setCellValueFactory(new PropertyValueFactory<>("fuelprice"));
        tyopeTable.setCellValueFactory(new PropertyValueFactory<>("fueltype"));

        columnTable.setItems(FuelList);
    }
    private void signUpNewFuel() {

        DBHandler4 dbHandler = new DBHandler4();

        String fueltype = type_field.getText();
        String fuelprice = price_field.getText();
        int idfuel = Integer.parseInt(idfuel_field.getText());

        Fuel fuel = new Fuel(idfuel, fuelprice, fueltype);

        dbHandler.signUpFuel(fuel);
    }
}

