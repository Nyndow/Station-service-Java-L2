package application.view;

import application.controller.AchatController;
import application.controller.ClientController;
import application.controller.ProduitController;
import application.model.GasProduct;
import application.model.Produit;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.*;

public class GasShop {
    private Map<String, GasProduct> gasProducts = new HashMap<>(); // Map to store gas products
    private ClientController clientController = new ClientController();
    private ProduitController produitController = new ProduitController();
    private AchatController achatController = new AchatController();

    public VBox getContent() {
        // Initialize gas products
        initializeGasProducts();

        // Create the main layout container
        VBox root = new VBox();
        root.setAlignment(Pos.CENTER);
        root.setSpacing(20);
        root.setPadding(new Insets(20));

        // Create a ChoiceBox for gas product selection
        ChoiceBox<String> gasProductChoiceBox = new ChoiceBox<>();
        gasProductChoiceBox.getItems().addAll(gasProducts.keySet());
        gasProductChoiceBox.setValue(gasProducts.keySet().iterator().next());

        // Create a label for available quantity
        Label availableQuantityLabel = new Label("Available Quantity: " + gasProducts.get(gasProductChoiceBox.getValue()).getAvailableQuantity());

        // Create a label for selected quantity
        Label selectedQuantityLabel = new Label("Selected Quantity: 0");

        // Create a grid pane to hold the quantity buttons
        GridPane quantityGridPane = new GridPane();
        quantityGridPane.setHgap(10);
        quantityGridPane.setVgap(10);

        // Add buttons 0 to 9 for quantity selection
        int buttonCount = 0;
        for (int row = 0; row < 2; row++) {
            for (int col = 0; col < 5; col++) {
                Button quantityButton = new Button(Integer.toString(buttonCount));
                quantityButton.setPrefWidth(60);
                quantityButton.setOnAction(event -> {
                    String selectedQuantity = selectedQuantityLabel.getText().split(":")[1].trim();
                    selectedQuantity += quantityButton.getText();
                    selectedQuantityLabel.setText("Selected Quantity: " + selectedQuantity);
                });
                quantityGridPane.add(quantityButton, col, row);
                buttonCount++;
            }
        }

        // Add comma button for decimal point
        Button commaButton = new Button(".");
        commaButton.setPrefWidth(60);
        commaButton.setOnAction(event -> {
            String selectedQuantity = selectedQuantityLabel.getText().split(":")[1].trim();
            selectedQuantity += ".";
            selectedQuantityLabel.setText("Selected Quantity: " + selectedQuantity);
        });
        quantityGridPane.add(commaButton, 0, 2);

        // Create the Confirm and Delete buttons
        Button confirmButton = new Button("Confirm");
        Button deleteButton = new Button("Delete");

        confirmButton.setOnAction(event -> {
            String selectedQuantityText = selectedQuantityLabel.getText().split(":")[1].trim();
            float selectedQuantity = Float.parseFloat(selectedQuantityText);
            GasProduct selectedGasProduct = gasProducts.get(gasProductChoiceBox.getValue());

            if (selectedQuantity <= selectedGasProduct.getAvailableQuantity()) {
                selectedGasProduct.setAvailableQuantity(selectedGasProduct.getAvailableQuantity() - selectedQuantity);
                availableQuantityLabel.setText("Available Quantity: " + selectedGasProduct.getAvailableQuantity());
                selectedQuantityLabel.setText("Selected Quantity: 0");
                System.out.println("Purchase confirmed. Selected quantity: " + selectedQuantity);
            } else {
                System.out.println("Insufficient available quantity!");
            }
        });

        deleteButton.setOnAction(event -> {
            selectedQuantityLabel.setText("Selected Quantity: 0");
        });

        // Update available quantity label when gas product selection changes
        gasProductChoiceBox.valueProperty().addListener((observable, oldValue, newValue) -> {
            availableQuantityLabel.setText("Available Quantity: " + gasProducts.get(newValue).getAvailableQuantity());
        });

        TextField CINField = new TextField();
        CINField.setPromptText("Enter CIN");
        // Create a text field for client name input
        TextField clientNameField = new TextField();
        clientNameField.setPromptText("Enter client name");
        clientNameField.setVisible(false);

        // Create the final Confirm button
        Button finalConfirmButton = new Button("Final Confirm");

        finalConfirmButton.setOnAction(event -> {
            String CIN = CINField.getText();
            String clientName = clientNameField.getText();

            // Check if CIN is registered
            boolean isRegistered = checkIfCINIsRegistered(CIN);

            if (!isRegistered) {
                // CIN is not registered, prompt for client name
                clientNameField.setVisible(true);
                finalConfirmButton.setVisible(true);
            }
            else {
                clientNameField.setVisible(false);
                finalConfirmButton.setVisible(true);
            }

            Map<String, Float> purchasedQuantities = new HashMap<>();

            // Iterate over the gas products and collect the purchased quantities
            for (String gasProduct : gasProducts.keySet()) {
                float purchasedQuantity = gasProducts.get(gasProduct).getInitialAvailableQuantity() - gasProducts.get(gasProduct).getAvailableQuantity();
                purchasedQuantities.put(gasProduct, purchasedQuantity);
            }

            // Perform further processing or storage of the purchased quantities and client information
            System.out.println("Client Name: " + clientName);
            System.out.println("Client CIN: " + CIN);
            System.out.println("Purchased Quantities:");
            for (String gasProduct : purchasedQuantities.keySet()) {
                float quantity = purchasedQuantities.get(gasProduct);
                System.out.println(gasProduct + ": " + quantity);
            }

            // Register the purchase
            registerPurchase(CIN, clientName, purchasedQuantities);
        });


        // Add the controls to the layout container
        root.getChildren().addAll(gasProductChoiceBox, availableQuantityLabel, selectedQuantityLabel, quantityGridPane,
                new HBox(confirmButton, deleteButton), CINField, clientNameField, finalConfirmButton);

        return root;
    }

    private boolean checkIfCINIsRegistered(String CIN) {
        return clientController.verifyExistance(CIN);
    }

    private void registerPurchase(String CIN, String clientName, Map<String, Float> purchasedQuantities) {
        // Example implementation to register the purchase
        // Replace this with your actual logic for registering the purchase in your data or performing further processing

        // Print the purchase details
        System.out.println("Purchase registered:");
        System.out.println("Client Name: " + clientName);
        System.out.println("Client CIN: " + CIN);
        System.out.println("Purchased Quantities:");
        for (String gasProduct : purchasedQuantities.keySet()) {
            float quantity = purchasedQuantities.get(gasProduct);
            System.out.println(gasProduct + ": " + quantity);
        }
    }

    private void initializeGasProducts() {
        ArrayList<Produit> gasTest = produitController.readProduit();
        for(Produit produit : gasTest)
        {
            gasProducts.put(produit.getDesignation(), new GasProduct(produit.getStock()));
        }
    }
}