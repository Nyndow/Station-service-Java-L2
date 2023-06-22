package application.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MyApp extends Application {
    private VBox rightSection;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Logiciel de gestion");

        // Top section (10%)
        Label titleLabel = new Label("Gas Station");

        // Left section (20%)
        Button CRUDButton = new Button("CRUD");
        Button HISTOButton = new Button("Histogramme");
        Button shopButton = new Button("Shop");

        VBox navBar = new VBox(CRUDButton, HISTOButton, shopButton);
        navBar.setSpacing(10);

        // Right section
        rightSection = new VBox();
        Label contentLabel = new Label("Content will be displayed here");
        rightSection.getChildren().add(contentLabel);

        // Divide vertical sections equally using layout containers
        HBox topSection = new HBox(titleLabel);
        VBox leftSection = new VBox(navBar);

        // Set vertical section proportions
        HBox.setHgrow(topSection, Priority.ALWAYS);
        VBox.setVgrow(leftSection, Priority.ALWAYS);
        VBox.setVgrow(rightSection, Priority.ALWAYS);

        // Outer split pane for top and bottom sections
        VBox searchPane = new VBox(10);
        searchPane.setPadding(new Insets(10));
        searchPane.getChildren().add(topSection);

        VBox addPane = new VBox(10);
        addPane.setPadding(new Insets(10));
        addPane.getChildren().addAll(leftSection);

        HBox bottomPane = new HBox(10);
        bottomPane.getChildren().addAll(addPane, rightSection);

        VBox rootPane = new VBox(10);
        rootPane.getChildren().addAll(searchPane, bottomPane);

        // Set action event for HomeButton
        CRUDButton.setOnAction(event -> {
            // Clear the current content of the rightSection
            rightSection.getChildren().clear();

            // Create an instance of the Home class
            CrudChoice home = new CrudChoice();

            // Get the content of the Home class
            VBox homeContent = home.getContent();

            // Set VBox to expand vertically and fill the rightSection
            //VBox.setVgrow(homeContent, Priority.ALWAYS);

            // Add the content to the rightSection
            //rightSection.getChildren().add(homeContent);
            rightSection.getChildren().setAll(homeContent);
        });

        HISTOButton.setOnAction(event -> {
            // Clear the current content of the rightSection
            rightSection.getChildren().clear();

            // Create an instance of the Home class
            Histogram home = new Histogram();

            // Get the content of the Home class
            VBox homeContent = home.getContent();

            // Set VBox to expand vertically and fill the rightSection
            //VBox.setVgrow(homeContent, Priority.ALWAYS);

            // Add the content to the rightSection
            //rightSection.getChildren().add(homeContent);
            rightSection.getChildren().setAll(homeContent);
        });

        shopButton.setOnAction(event -> {
            // Clear the current content of the rightSection
            rightSection.getChildren().clear();

            // Create an instance of the GasShop class
            GasShop gasShop = new GasShop();

            // Get the content of the GasShop class
            VBox gasShopContent = gasShop.getContent();

            // Add the content to the rightSection
            rightSection.getChildren().setAll(gasShopContent);
        });

        Scene scene = new Scene(rootPane, 800, 600);
        primaryStage.setScene(scene);
        primaryStage.show();
    }





    public static void main(String[] args) {
        launch(args);
    }
}