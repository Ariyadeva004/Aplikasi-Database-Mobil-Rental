package page;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import controller.PageController;

public class NavigationPage {

    private Scene scene;
    private BorderPane root;  // Root layout
    private HBox navBar;      // Navigation bar for buttons
    private StackPane contentArea; // Content area for dynamic content

    public NavigationPage() {
        init();  // Initialize components
    }

    private void init() {
        // Initialize navigation bar
        Button homeButton = new Button("Customer");
        Button menuButton = new Button("Rental");

        // Navigation bar layout
        navBar = new HBox(10, homeButton, menuButton);
        navBar.setAlignment(Pos.CENTER);
        navBar.setStyle("-fx-background-color: #333; -fx-padding: 10;");

        // Content area
        contentArea = new StackPane();
        contentArea.setStyle("-fx-background-color: #f0f0f0;");
        contentArea.setAlignment(Pos.CENTER);

        // Add navigation functionality
        homeButton.setOnAction(event -> PageController.setContent(new CustomerPage().getContent()));  // Set CustomerPage as content
        menuButton.setOnAction(event -> PageController.setContent(new RentalPage().getContent()));  // Set RentalPage as content

        // Setup root layout
        root = new BorderPane();
        root.setTop(navBar);
        root.setCenter(contentArea);

        // Set the root pane for PageController
        PageController.setRootPane(contentArea);  // Set the content area for dynamic updates
        PageController.setContent(new CustomerPage().getContent());  // Set initial content (CustomerPage)

        // Create scene
        scene = new Scene(root, 800, 500);
    }

    public Scene getScene() {
        return scene;  // Return the scene for the main stage
    }

    public StackPane getRootPane() {
        return contentArea;  // Return the root pane for PageController
    }
}
