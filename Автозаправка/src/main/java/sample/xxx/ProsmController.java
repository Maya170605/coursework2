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

public class ProsmController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TableView<Refueling> columnTable;

    @FXML
    private TableColumn<Refueling, String> dataTable;

    @FXML
    private TableColumn<Refueling, String> fueltypeTable;

    @FXML
    private TableColumn<Refueling, Integer> idrefuelingTable;

    @FXML
    private TableColumn<Refueling, String> markaTable;

    @FXML
    private Button nazadButton;

    @FXML
    void initialize() {
        nazadButton.setOnAction(event ->{
            nazadButton.getScene().getWindow().hide();

            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getResource("app2.fxml"));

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
        ObservableList<Refueling> RefuelingList = FXCollections.observableArrayList();
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/zzz", "root", "1111");
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT idrefueling, data, markaavto, fueltype FROM `refueling`");

            while (resultSet.next()) {
                int idrefueling = resultSet.getInt("idrefueling");
                String data = resultSet.getString("data");
                String markaavto = resultSet.getString("markaavto");
                String fueltype = resultSet.getString("fueltype");

                RefuelingList.add(new Refueling(idrefueling, data, markaavto, fueltype));
            }
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        idrefuelingTable.setCellValueFactory(new PropertyValueFactory<>("idrefueling"));
        dataTable.setCellValueFactory(new PropertyValueFactory<>("data"));
        markaTable.setCellValueFactory(new PropertyValueFactory<>("markaavto"));
        fueltypeTable.setCellValueFactory(new PropertyValueFactory<>("fueltype"));


        columnTable.setItems(RefuelingList);
    }

}
