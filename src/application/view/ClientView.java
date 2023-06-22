package application.view;

import application.controller.ClientController;
import application.model.Client;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Callback;

import java.util.ArrayList;
import java.util.Optional;

public class ClientView extends Application {

    private TableView<Client> tableView;
    private TextField searchField;
    private TextField CINField;
    private TextField nomClientField;
    private ClientController clientController = new ClientController();
    private ArrayList<Client> personList = clientController.readClient();
    private ObservableList<Client> clientList=FXCollections.observableArrayList(personList);


    public static void main(String[] args) {
        launch(args);
    }

    @SuppressWarnings("unchecked")
    @Override
    public void start(Stage primaryStage) {

        tableView = new TableView<>();
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Client, String> CINColumn = new TableColumn<>("CIN");
        CINColumn.setCellValueFactory(new PropertyValueFactory<>("CIN"));

        TableColumn<Client, String> nomClientColumn = new TableColumn<>("NomClient");
        nomClientColumn.setCellValueFactory(new PropertyValueFactory<>("nomClient"));

        TableColumn<Client, Void> actionColumn = new TableColumn<>("Actions");

        Callback<TableColumn<Client, Void>, TableCell<Client, Void>> cellFactory = param -> {
            final TableCell<Client, Void> cell = new TableCell<>() {
                private final Button deleteButton = new Button("Delete");
                private final Button modifyButton = new Button("Modify");

                {
                    deleteButton.setOnAction(event -> {
                        Client client = getTableView().getItems().get(getIndex());
                        showDeleteConfirmationDialog(client);
                    });

                    modifyButton.setOnAction(event -> {
                        Client client = getTableView().getItems().get(getIndex());
                        showModifyDialog(client);
                    });
                }

                @Override
                protected void updateItem(Void item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty) {
                        setGraphic(null);
                    } else {
                        HBox buttonsBox = new HBox(10);
                        buttonsBox.getChildren().addAll(modifyButton, deleteButton);
                        setGraphic(buttonsBox);
                    }
                }
            };
            return cell;
        };

        actionColumn.setCellFactory(cellFactory);

        tableView.getColumns().addAll(CINColumn, nomClientColumn, actionColumn);

        searchField = new TextField();
        searchField.setPromptText("Search by NomClient");
        searchField.setOnKeyReleased(event -> searchClients());

        CINField = new TextField();
        CINField.setPromptText("CIN");

        nomClientField = new TextField();
        nomClientField.setPromptText("NomClient");

        Button addButton = new Button("Add");
        addButton.setOnAction(event -> addClient());

        Button previousButton = new Button("Previous");
        previousButton.setOnAction(event -> {
            Home home = new Home();
            home.start(primaryStage);
        });

        VBox searchPane = new VBox(10);
        searchPane.setPadding(new Insets(10));
        searchPane.getChildren().add(searchField);

        VBox addPane = new VBox(10);
        addPane.setPadding(new Insets(10));
        addPane.getChildren().addAll(
                previousButton,
                new Label("CIN:"),
                CINField,
                new Label("NomClient:"),
                nomClientField,
                addButton
        );

        HBox bottomPane = new HBox(10);
        bottomPane.getChildren().addAll(addPane, tableView);

        HBox.setHgrow(tableView, Priority.ALWAYS);
        HBox.setHgrow(bottomPane, Priority.ALWAYS);

        VBox rootPane = new VBox(10);
        rootPane.getChildren().addAll(searchPane, bottomPane);

        Scene scene = new Scene(rootPane, 800, 600);

        primaryStage.setTitle("CRUD Clients Application");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Set the clientList as the items for the tableView
        tableView.setItems(clientList);
    }

    private void searchClients() {
        String searchText = searchField.getText().toLowerCase();
        ObservableList<Client> filteredList = FXCollections.observableArrayList();
        for (Client client : clientList) {
            if (client.getNomClient().toLowerCase().contains(searchText)) {
                filteredList.add(client);
            }
        }
        tableView.setItems(filteredList);
    }

    private void addClient() {
        String nomClient = nomClientField.getText();
        String CIN = CINField.getText();
        if (!nomClient.isEmpty() && !CIN.isEmpty()) {
            Client newClient = new Client(CIN , nomClient);
            clientController.createClient(CIN, nomClient);
            clientList.add(newClient);
            clearFields();
        }
    }

    private void showDeleteConfirmationDialog(Client client) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Delete Confirmation");
        alert.setHeaderText("Deleting Client : " + client.getNomClient());
        alert.setContentText("Are you sure you want to delete this client?");

        ButtonType okButton = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelButton = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
        alert.getButtonTypes().setAll(okButton, cancelButton);

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == okButton) {
            clientController.deleteClient(client.getCIN());
            clientList.remove(client);
        }
    }

    private void showModifyDialog(Client client) {
        Dialog<Client> dialog = new Dialog<>();
        dialog.setTitle("Modify Client");
        dialog.setHeaderText("Modify Client : " + client.getNomClient());

        ButtonType modifyButtonType = new ButtonType("Modify", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(modifyButtonType, ButtonType.CANCEL);

        GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setPadding(new Insets(20));


        TextField nomClientField = new TextField(client.getNomClient());

        gridPane.add(new Label("NomClient:"), 0, 0);
        gridPane.add(nomClientField, 1, 0);

        dialog.getDialogPane().setContent(gridPane);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == modifyButtonType) {

                String nomClient = nomClientField.getText();
                if (!nomClient.isEmpty()) {

                    client.setNomClient(nomClient);
                    clientController.updateClient(client.getCIN(),nomClient );
                    return client;
                }
            }
            return null;
        });

        dialog.showAndWait().ifPresent(updatedClient -> {
            tableView.refresh();
        });
    }

    private void clearFields() {
        nomClientField.clear();
        CINField.clear();
    }
}