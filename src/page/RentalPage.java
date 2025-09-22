package page;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import model.Rental;
import util.Connect;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Vector;

public class RentalPage {
    
    // Pane Components
    private BorderPane bp;
    private GridPane gp;
    private VBox mainVB;
    
    // TableView and Data
    private TableView<Rental> Rtable;
    private Vector<Rental> rentalData;

    // Customer form components
    private Label RheaderLbl, idcustLbl, dateLbl, statusLbl, priceLbl;
    private TextField statusTf, idcustTf, priceTf, dateTf;
    private Button RsubmitBtn, RDeleteBtn, RUpdateBtn, RSelectBtn;

    // Database connection
    private Connect connect = Connect.getInstance();

    public RentalPage() {
        init();
        setup();
        setTable();
        loadData();
    }
    
    private void init() {
        // Initialize the layout and components
        bp = new BorderPane();
        gp = new GridPane();
        rentalData = new Vector<>();

        // Labels and text fields
        RheaderLbl = new Label("Rental");
        idcustLbl = new Label("ID Customer");
        statusLbl = new Label("Car Status");
        priceLbl = new Label("Price");
        dateLbl = new Label ("Rental Date");
        
        statusTf = new TextField();
        idcustTf = new TextField();
        priceTf = new TextField();
        dateTf = new TextField("yyyy/mm/dd");
        
        // Submit button
        RsubmitBtn = new Button("Submit");
        RDeleteBtn = new Button("Delete");
        RUpdateBtn = new Button("Update");
        RSelectBtn = new Button ("Search");

        // VBox for main layout
        mainVB = new VBox(10);
    }

    private void setup() {
        // Setup GridPane layout for the form
        gp.add(RheaderLbl, 0, 0);
        gp.add(idcustLbl, 0, 1);
        gp.add(statusLbl, 0, 2);
        gp.add(priceLbl, 0, 3);
        gp.add(dateLbl, 0, 4);
        
        gp.add(idcustTf, 1, 1);
        gp.add(statusTf, 1, 2);
        gp.add(priceTf, 1, 3);
        gp.add(dateTf, 1, 4);
        
        gp.add(RsubmitBtn, 0, 5);
        gp.add(RDeleteBtn, 1, 5);
        gp.add(RUpdateBtn, 2, 5);
        gp.add(RSelectBtn, 3, 0);
        bp.setBottom(gp);

        // Set up TableView
        Rtable = new TableView<>();
        bp.setLeft(Rtable);
        
        // Add main layout to VBox
        mainVB.getChildren().add(bp);
        
        // Set action for the submit button
        RsubmitBtn.setOnAction(this::handleSubmit);
        RDeleteBtn.setOnAction(this::handleDelete);
        RUpdateBtn.setOnAction(this::handleUpdate);
        RSelectBtn.setOnAction(this::handleSelect);
    }

    private void setTable() {
        // Table columns
        TableColumn<Rental, String> idmobilColumn = new TableColumn<>("ID Mobil");
        TableColumn<Rental, String> idcustColumn = new TableColumn<>("ID Customer");
        TableColumn<Rental, Date> rentalDateColumn = new TableColumn<>("Rental Date");
        TableColumn<Rental, String> statusColumn = new TableColumn<>("Status");
        TableColumn<Rental, Double> priceColumn = new TableColumn<>("Price");


        // Set value factories for the columns
        idmobilColumn.setCellValueFactory(new PropertyValueFactory<>("idmobil"));
        idcustColumn.setCellValueFactory(new PropertyValueFactory<>("idcust"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        rentalDateColumn.setCellValueFactory(new PropertyValueFactory<>("rentaldate"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));


        // Add columns to table
        Rtable.getColumns().addAll(idcustColumn, idmobilColumn, rentalDateColumn, statusColumn, priceColumn);
    }

    private void loadData() {
        // Fetch customer data from the database and load into the table
        String query = "SELECT * FROM rental";
        connect.rs = connect.execQuery(query);
        try {
            rentalData.clear();  // Clear existing customer list
            while (connect.rs.next()) {
            	String idmobil = connect.rs.getString("idmobil");
                String idcust = connect.rs.getString("idcust");

             // Retrieve date as java.sql.Date and convert to LocalDate
                Date sqlDate = connect.rs.getDate("rentaldate");
                LocalDate rentaldate = (sqlDate != null) ? sqlDate.toLocalDate() : null;

                String status = connect.rs.getString("status");
                Double price = connect.rs.getDouble("price");

                rentalData.add(new Rental(idmobil, idcust, rentaldate, status, price));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        refreshTable();
        
        
    }

    private void addRental(String idcust, LocalDate rentaldate, String status, Double price) {
    	// Add new customer data to the database
        String query = String.format("INSERT INTO rental VALUES (0, '%s', '%s', '%s', '%f')",
                idcust, rentaldate, status, price);
        connect.execUpdate(query);
        
    }
    
    private void deleteRental(Integer idcust) {
    	String deleteQuery = String.format("DELETE FROM rental WHERE idcust = ('%d')", idcust);
    	connect.execUpdate(deleteQuery);
    }
    
    private void updateRental(String status, Integer idcust) {
    	String updateQuery = String.format("UPDATE FROM rental " 
    			+ "SET status = '%s'"
    			+ "WHERE idcust = ('%d')", status, idcust);
    	connect.execUpdate(updateQuery);
    }
    
    private void handleSubmit(ActionEvent event) {
        // Handle form submission	
    	String idcust = idcustTf.getText();
        String status = statusTf.getText();
        Double price = Double.parseDouble(priceTf.getText());
            
        // Parse the date
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd"); 
        LocalDate rentaldate = LocalDate.parse(dateTf.getText(), formatter);

        // Add rental to database
        addRental(idcust, rentaldate, status, price);

        // Clear form fields
        idcustTf.clear();
        statusTf.clear();
        priceTf.clear();
        priceTf.clear();

        // Refresh the table to show the new customer
        loadData();
    }

    private void handleDelete(ActionEvent Event) {
        // Handle form submission
        Integer idcust = Integer.parseInt(idcustTf.getText());
        String status = statusTf.getText();

        // Add customer to database
        updateRental(status, idcust);

        // Clear form fields
        idcustTf.clear();
        statusTf.clear();


        // Refresh the table to show the new customer
        loadData();
    }
    
    private void handleUpdate(ActionEvent Event) {
        // Handle form submission
        Integer idcust = Integer.parseInt(idcustTf.getText());

        // Add customer to database
        deleteRental(idcust);

        // Clear form fields
        idcustTf.clear();

        // Refresh the table to show the new customer
        loadData();
    }
    
    private void handleSelect(ActionEvent Event) {
    	
    }
    
    private void refreshTable() {
        // Refresh the TableView with the updated customer list
        ObservableList<Rental> obs = FXCollections.observableArrayList(rentalData);
        Rtable.setItems(obs);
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
