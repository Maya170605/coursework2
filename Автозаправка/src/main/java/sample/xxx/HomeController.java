package sample.xxx;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class HomeController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button columnButton;

    @FXML
    private Button nazadButton;


    @FXML
    private Button fuelButton;

    @FXML
    private Button polzovButton;

    @FXML
    void initialize() {
        columnButton.setOnAction(event -> openWindow(event));
        polzovButton.setOnAction(event -> openWindow(event));
        nazadButton.setOnAction(event -> openWindow(event));
        fuelButton.setOnAction(event -> openWindow(event));
    }

    private void openWindow(ActionEvent event) {
        try {
            String fxmlFile = "";
            if (event.getSource() == columnButton) {
                fxmlFile = "column.fxml";
            } else if (event.getSource() == polzovButton) {
                fxmlFile = "polz.fxml";
            } else if (event.getSource() == nazadButton) {
                fxmlFile = "hello-view.fxml";
            } else if (event.getSource() == fuelButton) {
                fxmlFile = "fuel.fxml";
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
