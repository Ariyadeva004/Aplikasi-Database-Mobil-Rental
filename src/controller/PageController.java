package controller;

import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;

public class PageController {

    private static StackPane rootPane;

    public static void setRootPane(StackPane root) {
        rootPane = root;
    }

    public static void setContent(Node content) {
        if (rootPane == null) {
            System.err.println("Root pane is not set! Cannot display content.");
            return;
        }

        if (content == null) {
            System.err.println("Content is null. Cannot add null content to the root pane.");
            return;
        }

        Platform.runLater(() -> {
            rootPane.getChildren().clear();
            rootPane.getChildren().add(content);
        });
    }
}
