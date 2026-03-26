package application.view;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CrudChoice {
    private VBox content;

    public VBox getContent() {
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
            clients.start(new Stage());
        });

        produitButton.setOnAction(event -> {
            ProduitView produit = new ProduitView();
            produit.start(new Stage());
        });

        entreesButton.setOnAction(event -> {
            EntreeView entrees = new EntreeView();
            entrees.start(new Stage());
        });

        achatsButton.setOnAction(event -> {
            AchatView achats = new AchatView();
            achats.start(new Stage());
        });

        servicesButton.setOnAction(event -> {
            ServiceView services = new ServiceView();
            services.start(new Stage());
        });

        entretiensButton.setOnAction(event -> {
            EntretienView entretiens = new EntretienView();
            entretiens.start(new Stage());
        });

        HBox hbox = new HBox(10); // Set spacing between buttons
        hbox.setPadding(new Insets(10));
        hbox.getChildren().addAll(
                clientsButton, produitButton, entreesButton, achatsButton, servicesButton, entretiensButton);

        content = new VBox(10);
        content.setPadding(new Insets(10));
        content.getChildren().add(hbox);

        return content;
    }
}