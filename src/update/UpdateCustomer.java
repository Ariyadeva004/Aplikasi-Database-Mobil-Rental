package update;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateCustomer extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Form fields
        TextField customerIdField = new TextField();
        customerIdField.setPromptText("Customer ID");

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
            String customerId = customerIdField.getText();
            String name = nameField.getText();
            String phone = phoneField.getText();
            String address = addressField.getText();

            try (Connection con = DatabaseConnection.getConnection()) {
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
            } catch (Exception e) {
                e.printStackTrace();
                resultLabel.setText("Error updating customer.");
            }
        });

        // Layout
        VBox layout = new VBox(10, customerIdField, nameField, phoneField, addressField, updateButton, resultLabel);
        Scene scene = new Scene(layout, 400, 300);

        primaryStage.setTitle("Update Customer");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}