package controller;

import com.jfoenix.controls.JFXTextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CustomerController {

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
    private TableView tblCustomerView;

    @FXML
    private JFXTextField txtCity;

    @FXML
    private JFXTextField txtName;

    @FXML
    private JFXTextField txtSalary;

    @FXML
    private JFXTextField txtid;

    public void btnReloadOnAction(ActionEvent actionEvent) {
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/thogakade", "root", "yasas#4513");
            System.out.println("Connection Object: "+connection);


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void btnAddOnAction(ActionEvent actionEvent) {
    }
}