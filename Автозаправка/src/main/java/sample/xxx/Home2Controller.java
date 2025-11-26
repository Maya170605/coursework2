package sample.xxx;


import java.io.IOException;
import java.net.URL;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class Home2Controller extends DatabaseHandler{

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button dobavButton;

    @FXML
    private Button nazadButton;

    @FXML
    private Button prosmButton;

    @FXML
    private Button redactButton;

    @FXML
    void initialize() {
        dobavButton.setOnAction(event -> openWindow(event));
        prosmButton.setOnAction(event -> openWindow(event));
        nazadButton.setOnAction(event -> openWindow(event));
        redactButton.setOnAction(event -> openWindow(event));
    }
    private void openWindow(ActionEvent event) {
        try {
            String fxmlFile = "";
            if (event.getSource() == dobavButton) {
                dobavButton.getScene().getWindow().hide();
                fxmlFile = "dobav.fxml";
            } else if (event.getSource() == prosmButton) {
                prosmButton.getScene().getWindow().hide();
                fxmlFile = "prosm.fxml";
            } else if (event.getSource() == nazadButton) {
                nazadButton.getScene().getWindow().hide();
                String query = "UPDATE users SET is_online = ? WHERE is_online = ?";
                try {
                    PreparedStatement prSt = getDbConnection().prepareStatement(query);
                    prSt.setBoolean(1, false);
                    prSt.setBoolean(2, true);
                    prSt.executeUpdate();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
                fxmlFile = "hello-view.fxml";
            } else if (event.getSource() == redactButton) {
                redactButton.getScene().getWindow().hide();
                fxmlFile = "redact.fxml";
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
