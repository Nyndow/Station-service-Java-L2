package application.view;

import application.controller.ClientController;
import application.controller.ServiceController;
import application.model.Service;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class ServiceShop {
    private VBox content;

    private ServiceController serviceController = new ServiceController();
    private ClientController clientController = new ClientController();
    private ArrayList<Service> serviceTest = serviceController.readService();
    private String[] services = new String[serviceTest.size()];
    //private ObservableList<Service> serviceList = FXCollections.observableArrayList(serviceTest);
    private VBox layout;

    private StackPane serviceDisplayPane;
    private Label serviceLabel;
    private List<Button> serviceButtons;
    private Map<String, String> clientData;
    private TextField cinField;
    private TextField nameField;
    //private Button validateButton;
    private Button registerButton;
    private boolean nameFieldAdded;

    public VBox getContent() {

        for (int i = 0; i < serviceTest.size(); i++) {
            Service service = serviceTest.get(i);
            services[i] = service.getService();
        }

        // Initialize the layout
        layout = new VBox(10);
        layout.setPadding(new Insets(10));
        layout.setAlignment(Pos.CENTER);

        // Initialize the service display pane
        serviceDisplayPane = new StackPane();
        serviceDisplayPane.setPadding(new Insets(10));
        serviceLabel = new Label("No service chosen");
        serviceLabel.setStyle("-fx-font-size: 20;");
        serviceDisplayPane.getChildren().add(serviceLabel);

        // Create the tile pane for service choices
        TilePane serviceChoicePane = new TilePane();
        serviceChoicePane.setPadding(new Insets(10));
        serviceChoicePane.setHgap(10);
        serviceChoicePane.setVgap(10);
        serviceChoicePane.setAlignment(Pos.CENTER);

        // Initialize the list of service buttons
        serviceButtons = new ArrayList<>();

        // Add service choice buttons to the tile pane
        for (String service : services) {
            Button serviceButton = createServiceButton(service);
            serviceChoicePane.getChildren().add(serviceButton);
            serviceButtons.add(serviceButton);
        }

        // Initialize the client data map
        clientData = new HashMap<>();
        clientData.put("123456789", "John Smith");
        clientData.put("987654321", "Jane Doe");

        // Initialize the CIN field
        cinField = new TextField();
        cinField.setPromptText("Enter CIN");


        // Initialize the name field
        nameField = new TextField();
        nameField.setPromptText("Enter Name");


        // Initialize the validate button
        //validateButton = new Button("Verify");
        //validateButton.setOnAction(event -> validateCIN());

        cinField.textProperty().addListener((observable, oldValue, newValue) -> validateCIN());

        // Initialize the register button
        registerButton = new Button("Validate");
        registerButton.setOnAction(event -> registerServiceChoices());

        // Add the CIN field, validate button, service choice pane, register button, and service display pane to the layout
        layout.getChildren().addAll(new Label("CIN:"), cinField, new Label("Choose service(s):"), serviceChoicePane, registerButton, serviceDisplayPane);

        // Create the scene and set it to the stage


        content = new VBox(10);
        content.setPadding(new Insets(10));
        content.getChildren().add(layout);

        nameFieldAdded = false;

        return content;

    }






    private Button createServiceButton(String serviceName) {
        Button serviceButton = new Button(serviceName);
        serviceButton.setOnAction(event -> toggleServiceChoice(serviceButton));
        serviceButton.setPrefWidth(120);
        serviceButton.setPrefHeight(40);
        serviceButton.setBackground(new Background(new BackgroundFill(Color.WHITE, CornerRadii.EMPTY, Insets.EMPTY)));
        return serviceButton;
    }

    private void toggleServiceChoice(Button serviceButton) {
        Color selectedColor = Color.LIGHTBLUE;
        Color deselectedColor = Color.WHITE;

        if (serviceButton.getBackground().getFills().get(0).getFill().equals(selectedColor)) {
            serviceButton.setBackground(new Background(new BackgroundFill(deselectedColor, CornerRadii.EMPTY, Insets.EMPTY)));
        } else {
            serviceButton.setBackground(new Background(new BackgroundFill(selectedColor, CornerRadii.EMPTY, Insets.EMPTY)));
        }
    }

    private void validateCIN() {
        String cin = cinField.getText();

        if (cin.isEmpty()) {
            // Remove nameField if it exists in the layout
            if (nameFieldAdded && layout.getChildren().contains(nameField)) {
                layout.getChildren().removeAll(new Label("Name:"), nameField);
                nameFieldAdded = false;
            }
            return;
        }

        boolean verificationClient = clientController.verifyExistance(cin);

        if (verificationClient) {
            // CIN already exists in data, no need to enter name
            String clientName = clientController.getClient(cin);
            showServiceRegistration(clientName);
            displaySelectedServices(clientName); // Display selected services

            // Remove nameField if it exists in the layout
            if (nameFieldAdded && layout.getChildren().contains(nameField)) {
                layout.getChildren().removeAll(new Label("Name:"), nameField);
                nameFieldAdded = false;
            }

        } else {
            // CIN not found in data, show name field if it hasn't been added yet
            if (!nameFieldAdded && !layout.getChildren().contains(nameField)) {
                layout.getChildren().addAll(new Label("Name:"), nameField);
                nameFieldAdded = true;
            }
        }
    }

    private void showServiceRegistration(String clientName) {
        // Update the service display pane to show the registered services
        serviceLabel.setText("Selected service(s) for " + clientName + ":");

        // Disable service buttons after registration
        for (Button serviceButton : serviceButtons) {
            serviceButton.setDisable(true);
        }

        // Disable the register button after registration
        registerButton.setDisable(true);
    }

    private void registerServiceChoices() {
        String cin = cinField.getText();
        String name = nameField.getText();

        if (!cin.isEmpty() && !name.isEmpty()) {
            // Register the client data
            clientData.put(cin, name);

            // Display selected services
            displaySelectedServices(name);
        } else {
            serviceLabel.setText("Please enter CIN and Name");
        }
    }

    private void displaySelectedServices(String clientName) {
        // Handle the selected services
        List<String> selectedServices = new ArrayList<>();
        for (Button serviceButton : serviceButtons) {
            if (serviceButton.getBackground().getFills().get(0).getFill().equals(Color.LIGHTBLUE)) {
                selectedServices.add(serviceButton.getText());
            }
        }

        if (!selectedServices.isEmpty()) {
            // Show the registered services
            showServiceRegistration(clientName);

            // Display the selected services
            serviceLabel.setText("Selected service(s) for " + clientName + ": " + selectedServices);
        } else {
            serviceLabel.setText("No service chosen");
        }
    }
}