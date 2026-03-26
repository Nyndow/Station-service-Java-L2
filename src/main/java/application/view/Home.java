package application.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;

public class Home extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Home");

        // Create buttons for each CRUD operation
        Button clientsButton = new Button("Clients");
        Button produitButton = new Button("Produit");
        Button entreesButton = new Button("Entrees");
        Button achatsButton = new Button("Achats");
        Button servicesButton = new Button("Services");
        Button entretiensButton = new Button("Entretiens");

        // Set button actions

        clientsButton.setOnAction(event -> {
            ClientView clients = new ClientView();
            clients.start(primaryStage);
        });

        produitButton.setOnAction(event -> {
            ProduitView produit = new ProduitView();
            produit.start(primaryStage);
        });

        entreesButton.setOnAction(event -> {
            EntreeView entrees = new EntreeView();
            entrees.start(primaryStage);
        });

        achatsButton.setOnAction(event -> {
            AchatView achats = new AchatView();
            achats.start(primaryStage);
        });

        servicesButton.setOnAction(event -> {
            ServiceView services = new ServiceView();
            services.start(primaryStage);
        });

        entretiensButton.setOnAction(event -> {
            EntretienView entretiens = new EntretienView();
            entretiens.start(primaryStage);
        });

        HBox hbox = new HBox(10); // Set spacing between buttons
        hbox.setPadding(new Insets(10));
        hbox.getChildren().addAll(clientsButton,produitButton , entreesButton, achatsButton, servicesButton, entretiensButton);

        // Create a VBox for the layout
        //VBox vbox = new VBox(10);
        //vbox.setPadding(new Insets(10));
        //vbox.getChildren().addAll(hbox, produitButton);

        // Set VBox to expand vertically and align "Produit" button to the bottom
        //VBox.setVgrow(hbox, Priority.ALWAYS);
        //VBox.setMargin(produitButton, new Insets(50, 50, 0, 0)); // Set top margin for "Produit" button

        Scene scene = new Scene(hbox, 400, 300);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}