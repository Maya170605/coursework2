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

public class ColumnController extends DatabaseHadler3{

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TableView<Column> columnTable;

    @FXML
    private TableColumn<Column, String> columnlocationTable;

    @FXML
    private TextField columnlocation_field;

    @FXML
    private TableColumn<Column, String> columntypeTable;

    @FXML
    private TextField columntype_field;

    @FXML
    private TableColumn<Column, Integer> idcolumnType;

    @FXML
    private TextField idcolumn_field;

    @FXML
    private Button insertTableButton;

    @FXML
    private Button nazadButton;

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

             signUpNewColumn();
        });
        ObservableList<Column> ColumnsList = FXCollections.observableArrayList();
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/zzz", "root", "1111");
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT idcolumn, columntype, columnlocation FROM `column`");

            while (resultSet.next()) {
                int idcolumn = resultSet.getInt("idcolumn");
                String columntype = resultSet.getString("columntype");
                String columnlocation = resultSet.getString("columnlocation");
                ColumnsList.add(new Column(idcolumn, columntype, columnlocation));
            }
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        idcolumnType.setCellValueFactory(new PropertyValueFactory<>("idcolumn"));
        columntypeTable.setCellValueFactory(new PropertyValueFactory<>("columntype"));
        columnlocationTable.setCellValueFactory(new PropertyValueFactory<>("columnlocation"));

        columnTable.setItems(ColumnsList);

    }
    private void signUpNewColumn() {

        DatabaseHadler3 dbHandler = new DatabaseHadler3();

        String columntype = columntype_field.getText();
       String columnlocation = columnlocation_field.getText();
       int idcolumn = Integer.parseInt(idcolumn_field.getText());


        Column column = new Column(idcolumn, columntype, columnlocation);

        dbHandler.signUpColumn(column);
   }
}
