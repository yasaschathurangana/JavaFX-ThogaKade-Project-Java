package controller;

import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.CustomerModel;

import java.net.URL;
import java.sql.*;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class CustomerController implements Initializable {

    @FXML
    private Button btnAddOnAction;

    @FXML
    private Button btnReloadOnAction;

    @FXML
    private TableColumn tblColCity;

    @FXML
    private TableColumn tblColName;

    @FXML
    private TableColumn tblColSalary;

    @FXML
    private TableColumn tblColoumnID;

    @FXML
    private TableView <CustomerModel> tblCustomerView;

    @FXML
    private JFXTextField txtCity;

    @FXML
    private JFXTextField txtName;

    @FXML
    private JFXTextField txtSalary;

    @FXML
    private JFXTextField txtid;

    public void btnReloadOnAction(ActionEvent actionEvent) {
        tblColoumnID.setCellValueFactory(new PropertyValueFactory<>("id"));
        tblColName.setCellValueFactory(new PropertyValueFactory<>("name"));
        tblColCity.setCellValueFactory(new PropertyValueFactory<>("city"));
        tblColSalary.setCellValueFactory(new PropertyValueFactory<>("salary"));
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/thogakade", "root", "yasas#4513");
            System.out.println("Connection Object: "+connection);

            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM customer");
            System.out.println("Resultset Object: "+resultSet);

            ArrayList<CustomerModel> customerModelArrayList = new ArrayList<>();

            while (resultSet.next()){
                customerModelArrayList.add(
                        new CustomerModel(
                                resultSet.getString(1),
                                resultSet.getString(2),
                                resultSet.getString(3),
                                resultSet.getDouble(4)
                        )
                );
            }

            System.out.println(customerModelArrayList);

            tblCustomerView.setItems(FXCollections.observableArrayList(customerModelArrayList));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void btnAddOnAction(ActionEvent actionEvent) {
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        btnReloadOnAction(new ActionEvent());
    }
}