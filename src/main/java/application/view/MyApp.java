package application;

import application.view.*;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

public class MyApp extends Application {
    private VBox rightSection;
    private VBox lastSection;
    private Stage primaryStage;

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        primaryStage.setTitle("Logiciel de gestion");

        // Top section (10%)
        Label titleLabel = new Label("Gas Station");

        // Add white border to the topSection
        BorderPane topSection = new BorderPane(titleLabel);
        topSection.setBorder(new Border(new BorderStroke(Color.WHITE, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));

        // Left section (20%)
        Button CRUDButton = new Button("CRUD");
        Button shopButton = new Button("Shop");
        Button ServiceShopButton = new Button("ServiceShop");

        VBox navBar = new VBox();
        navBar.setSpacing(10);
        navBar.getChildren().addAll(CRUDButton, shopButton ,ServiceShopButton );

        // Right section
        rightSection = new VBox();
        Label contentLabel = new Label("Content will be displayed here");
        rightSection.setBorder(new Border(new BorderStroke(Color.WHITE, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));
        rightSection.getChildren().add(contentLabel);

        // Last section with black background and border
        lastSection = new VBox();
        //lastSection.setBackground(new Background(new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY)));
        lastSection.setBorder(new Border(new BorderStroke(Color.WHITE, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));

        // Add the histogram to the lastSection
        Histogram histogram = new Histogram();
        VBox histogramContent = histogram.getContent();
        lastSection.getChildren().setAll(histogramContent);

        // New section (25%)
        // New section (25%)
        VBox footerSection = new VBox();
        footerSection.setBorder(new Border(new BorderStroke(Color.WHITE, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));
        footerSection.setPadding(new Insets(10));

        // Create an instance of the Ranking class
        Ranking ranking = new Ranking();

        // Get the content of the Ranking class
        VBox rankingContent = ranking.getContent();

        // Add the content to the footerSection
        footerSection.getChildren().setAll(rankingContent);


        // Divide vertical sections using layout containers
        VBox leftSection = new VBox(navBar);
        leftSection.setBorder(new Border(new BorderStroke(Color.WHITE, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));

        // Set vertical section proportions
        VBox.setVgrow(leftSection, Priority.ALWAYS);
        VBox.setVgrow(rightSection, Priority.ALWAYS);
        VBox.setVgrow(lastSection, Priority.ALWAYS);
        VBox.setVgrow(footerSection, Priority.ALWAYS);

        // Outer split pane for top and bottom sections
        VBox searchPane = new VBox(10);
        searchPane.setPadding(new Insets(10));
        searchPane.getChildren().add(topSection);

        VBox addPane = new VBox(10);
        addPane.setPadding(new Insets(10));
        addPane.getChildren().addAll(leftSection);

        GridPane bottomPane = new GridPane();
        ColumnConstraints column1 = new ColumnConstraints();
        column1.setHgrow(Priority.ALWAYS);
        ColumnConstraints column2 = new ColumnConstraints();
        column2.setHgrow(Priority.ALWAYS);
        bottomPane.getColumnConstraints().addAll(column1, column2);
        bottomPane.add(addPane, 0, 0);
        bottomPane.add(rightSection, 1, 0);
        bottomPane.add(lastSection, 2, 0);
        bottomPane.add(footerSection, 0, 1, 3, 1); // Add footerSection spanning all columns

        VBox.setVgrow(bottomPane, Priority.ALWAYS);

        VBox rootPane = new VBox(10);
        rootPane.getChildren().addAll(searchPane, bottomPane);

        // Set button widths to match leftSection
        double leftSectionWidth = leftSection.getWidth();
        CRUDButton.setMinWidth(leftSectionWidth);
        CRUDButton.setMaxWidth(Double.MAX_VALUE);
        shopButton.setMinWidth(leftSectionWidth);
        shopButton.setMaxWidth(Double.MAX_VALUE);
        ServiceShopButton.setMinWidth(leftSectionWidth);
        ServiceShopButton.setMaxWidth(Double.MAX_VALUE);

        // Set action event for HomeButton
        CRUDButton.setOnAction(event -> {
            // Clear the current content of the rightSection
            rightSection.getChildren().clear();

            // Create an instance of the Home class
            CrudChoice home = new CrudChoice();

            // Get the content of the Home class
            VBox homeContent = home.getContent();

            // Add the content to the rightSection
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

        ServiceShopButton.setOnAction(event -> {
            // Clear the current content of the rightSection
            rightSection.getChildren().clear();

            // Create an instance of the GasShop class
            ServiceShop ServiceShop = new ServiceShop();

            // Get the content of the GasShop class
            VBox ServiceShopContent = ServiceShop.getContent();

            // Add the content to the rightSection
            rightSection.getChildren().setAll(ServiceShopContent);
        });

        Scene scene = new Scene(rootPane);
        primaryStage.setScene(scene);
        primaryStage.setFullScreen(true);
        primaryStage.show();

        // Listen for fullscreen property changes
        primaryStage.fullScreenProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue) {
                primaryStage.setMaximized(true);
            }
        });

        // Listen for Escape key press to exit fullscreen
        scene.addEventHandler(KeyEvent.KEY_PRESSED, event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                primaryStage.setFullScreen(false);
            }
        });

        // Handle window close request to exit fullscreen and maximize
        primaryStage.setOnCloseRequest((WindowEvent event) -> {
            primaryStage.setFullScreen(false);
            primaryStage.setMaximized(true);
        });
    }

    public static void main(String[] args) {
        launch(args);
    }
}