package page;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.Customer;
import util.Connect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Vector;

public class CustomerPage {
    
    // Pane Components
    private BorderPane bp;
    private GridPane gp;
    private VBox mainVB;
    
    // TableView and Data
    private TableView<Customer> Ctable;
    private Vector<Customer> customer;

    // Customer form components
    private Label CheaderLbl, nameLbl, phoneLbl, nikLbl, addressLbl;
    private TextField nameTf, phoneTf, nikTf, addressTf;
    private Button CsubmitBtn, CDeleteBtn, CUpdateBtn;
    // Database connection
    private Connect connect = Connect.getInstance();
	private Integer tempId = null;

    public CustomerPage() {
        init();
        setup();
        setTable();
        loadData();
    }
    
    private void init() {
        // Initialize the layout and components
        bp = new BorderPane();
        gp = new GridPane();
        customer = new Vector<>();

        // Labels and text fields
        CheaderLbl = new Label("Customer");
        nameLbl = new Label("Name");
        phoneLbl = new Label("Phone");
        nikLbl = new Label("NIK");
        addressLbl = new Label("Address");

        nameTf = new TextField();
        phoneTf = new TextField();
        nikTf = new TextField();
        addressTf = new TextField();

        // Submit button
        CsubmitBtn = new Button("Submit");
        CDeleteBtn = new Button("Delete");
        CUpdateBtn = new Button("Update");

        // VBox for main layout
        mainVB = new VBox(10);
    }

    private void setup() {
        // Setup GridPane layout for the form
        gp.add(CheaderLbl, 0, 0);
        gp.add(nameLbl, 0, 1);
        gp.add(phoneLbl, 0, 2);
        gp.add(nikLbl, 0, 3);
        gp.add(addressLbl, 0, 4);
        
        gp.add(nameTf, 1, 1);
        gp.add(phoneTf, 1, 2);
        gp.add(nikTf, 1, 3);
        gp.add(addressTf, 1, 4);
        
        gp.add(CsubmitBtn, 0, 5);
        gp.add(CDeleteBtn, 1, 5);
        gp.add(CUpdateBtn, 2, 5);
        bp.setBottom(gp);

        // Set up TableView
        Ctable = new TableView<>();
        bp.setLeft(Ctable);
        
        // Add main layout to VBox
        mainVB.getChildren().add(bp);
        
        // Set action for the submit button
        CsubmitBtn.setOnAction(this::handleSubmit);
        CDeleteBtn.setOnAction(this::handleDelete);
        CUpdateBtn.setOnAction(this::handleUpdate);
    }

    private void setTable() {
        // Table columns
        TableColumn<Customer, Integer> idcustColumn = new TableColumn<>("ID Customer");
        TableColumn<Customer, String> nameColumn = new TableColumn<>("Customer Name");
        TableColumn<Customer, Integer> phoneColumn = new TableColumn<>("Phone");
        TableColumn<Customer, Integer> nikColumn = new TableColumn<>("NIK");
        TableColumn<Customer, String> addressColumn = new TableColumn<>("Address");

        // Set value factories for the columns
        idcustColumn.setCellValueFactory(new PropertyValueFactory<>("idcust"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));
        nikColumn.setCellValueFactory(new PropertyValueFactory<>("nik"));
        addressColumn.setCellValueFactory(new PropertyValueFactory<>("address"));

        // Add columns to table
        Ctable.getColumns().addAll(idcustColumn, nameColumn, phoneColumn, nikColumn, addressColumn);
    }

    private void loadData() {
        // Fetch customer data from the database and load into the table
        String query = "SELECT * FROM customer";
        connect.rs = connect.execQuery(query);
        try {
            customer.clear();  // Clear existing customer list
            while (connect.rs.next()) {
                Integer idcust = connect.rs.getInt("idcust");
                String name = connect.rs.getString("Name");
                Integer phone = connect.rs.getInt("Phone");
                Integer nik = connect.rs.getInt("NIK");
                String address = connect.rs.getString("Address");

                customer.add(new Customer(idcust, name, phone, nik, address));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        refreshTable();
        
        //
        Ctable.setOnMouseClicked (event -> {
        	TableSelectionModel <Customer> tableSelectionModel
        		= Ctable.getSelectionModel();
        	tableSelectionModel.setSelectionMode(SelectionMode.SINGLE);
        	Customer cust = tableSelectionModel.getSelectedItem();
        	
        	nameTf.setText(cust.getName());
        	phoneTf.setText(cust.getPhone().toString());
        	nikTf.setText(cust.getNik().toString());
        	addressTf.setText(cust.getAddress());
        	tempId   = cust.getIdcust();
        });
        
    }

    private void addCustomer(String name, Integer phone, Integer nik, String address) {
        // Add new customer data to the database
        String query = String.format("INSERT INTO customer (name, phone, nik, address) VALUES ('%s', %d, %d, '%s')",
                name, phone, nik, address);
        connect.execUpdate(query);
    }
    
   
    private void deleteCustomer(String idcust) {
    	String deleteQuery = String.format("DELETE FROM customer WHERE idcust = ('%s')", idcust);
    	connect.execUpdate(deleteQuery);
    }
    
    private void handleSubmit(ActionEvent event) {
        // Handle form submission
            String name = nameTf.getText();
            Integer phone = Integer.parseInt(phoneTf.getText());
            Integer nik = Integer.parseInt(nikTf.getText());
            String address = addressTf.getText();

            // Basic validation
            if (name.isEmpty() || phoneTf.getText().isEmpty() || nikTf.getText().isEmpty() || address.isEmpty()) {
                showAlert("Error", "All fields are required!");
                return;
            }

            // Add customer to database
            addCustomer(name, phone, nik, address);

            // Clear form fields
            nameTf.clear();
            phoneTf.clear();
            nikTf.clear();
            addressTf.clear();

            // Refresh the table to show the new customer
            loadData();
    }
    

    	private void handleUpdate (Stage primaryStage) {

    }
    	// Form fields
        TextField idcustTf = new TextField();
        idcustTf.setPromptText("Customer ID");

        TextField nameField = new TextField();
        nameField.setPromptText("Name");

        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone");

        TextField addressField = new TextField();
        addressField.setPromptText("Address");

        Button updateButton = new Button("Update Customer");

        Label resultLabel = new Label();

        // Button action
        updateButton.setOnAction(event -> {
            String idcust = idcustTf.getText();
            String name = nameField.getText();
            String phone = phoneField.getText();
            String address = addressField.getText();

                String sql = "UPDATE Customer SET Name = ?, Phone = ?, Address = ? WHERE CustomerID = ?";
                PreparedStatement pstmt = con.prepareStatement(sql);
                pstmt.setString(1, name);
                pstmt.setString(2, phone);
                pstmt.setString(3, address);
                pstmt.setString(4, customerId);

                int rowsAffected = pstmt.executeUpdate();
                if (rowsAffected > 0) {
                    resultLabel.setText("Customer updated successfully!");
                } else {
                    resultLabel.setText("Customer not found.");
                }

        // Layout
        VBox layout = new VBox(10, customerIdField, nameField, phoneField, addressField, updateButton, resultLabel);
        Scene scene = new Scene(layout, 400, 300);

        primaryStage.setTitle("Update Customer");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void handleDelete(ActionEvent Event) {
        // Handle form submission
        String name = nameTf.getText();
        Integer phone = Integer.parseInt(phoneTf.getText());
        Integer nik = Integer.parseInt(nikTf.getText());
        String address = addressTf.getText();

        // Basic validation
        if (name.isEmpty() || phoneTf.getText().isEmpty() || nikTf.getText().isEmpty() || address.isEmpty()) {
            showAlert("Error", "All fields are required!");
            return;
        }

        // Add customer to database
        deleteCustomer(name);

        // Clear form fields
        nameTf.clear();
        phoneTf.clear();
        nikTf.clear();
        addressTf.clear();

        // Refresh the table to show the new customer
        loadData();
    }
    
    private void refreshTable() {
        // Refresh the TableView with the updated customer list
        ObservableList<Customer> obs = FXCollections.observableArrayList(customer);
        Ctable.setItems(obs);
    }

    private void showAlert(String title, String message) {
        // Show an alert dialog to the user
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public VBox getContent() {
        return mainVB;
    }
}
