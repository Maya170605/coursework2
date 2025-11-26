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

public class DobavController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextField data_field;

    @FXML
    private Button dobavButton;

    @FXML
    private TextField fueltype_field;

    @FXML
    private TextField marka_field;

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
        dobavButton.setOnAction(event -> {

            SignUpNewRefueling();
        });
    }

    private void SignUpNewRefueling() {
        DatabaseHandlerR dbHandler = new DatabaseHandlerR();

        String data = data_field.getText();
        String markaavto = marka_field.getText();
        String fueltype = fueltype_field.getText();
        int idrefueling = 0;

        Refueling refueling = new Refueling(idrefueling, data, markaavto, fueltype);

        dbHandler.signUpRefueling(refueling);
    }

}
