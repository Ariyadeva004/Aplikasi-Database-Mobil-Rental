package main;

import javafx.application.Application;
import javafx.stage.Stage;
import page.NavigationPage;
import controller.PageController;

public class Main extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        NavigationPage navigationPage = new NavigationPage();  // Create the navigation page
        primaryStage.setScene(navigationPage.getScene());  // Set the scene from the navigation page
        primaryStage.setTitle("Navigation Example");
        primaryStage.show();

        // Set the root pane (assumed to be a StackPane in the navigation page)
        PageController.setRootPane(navigationPage.getRootPane());  // This is where setRootPane is used
    }

    public static void main(String[] args) {
        launch(args);
    }
}
