package application.view;
import application.controller.ServiceController;
import application.model.Service;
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
import javafx.scene.control.Alert.AlertType;

import java.util.ArrayList;

@SuppressWarnings("unchecked")
public class ServiceView extends Application {

    private TableView<Service> tableView;
    private TextField serviceField;
    private TextField prixField;

    private ServiceController serviceController = new ServiceController();
    private ArrayList<Service> clientList = serviceController.readService();
    private ObservableList<Service> serviceList=FXCollections.observableArrayList(clientList);

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        tableView = new TableView<>();
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY); // Allow table columns to adapt their width

        TableColumn<Service, Integer> idColumn = new TableColumn<>("numServ");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Service, String> serviceColumn = new TableColumn<>("Service");
        serviceColumn.setCellValueFactory(new PropertyValueFactory<>("service"));

        TableColumn<Service, String> prixColumn = new TableColumn<>("Prix");
        prixColumn.setCellValueFactory(new PropertyValueFactory<>("prix"));

        TableColumn<Service, Void> actionColumn = new TableColumn<>("Buttons");

        Callback<TableColumn<Service, Void>, TableCell<Service, Void>> cellFactory = param -> {
            final TableCell<Service, Void> cell = new TableCell<>() {
                private final Button deleteButton = new Button("Delete");
                private final Button modifyButton = new Button("Modify");

                {
                    deleteButton.setOnAction(event -> {
                        Service Service = getTableView().getItems().get(getIndex());

                        serviceController.deleteService(Service.getId());
                        serviceList.remove(Service);
                    });

                    deleteButton.setText("Delete");

                    modifyButton.setOnAction(event -> {
                        Service Service = getTableView().getItems().get(getIndex());
                        showModifyDialog(Service);
                    });

                    modifyButton.setText("Modify");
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

        tableView.getColumns().addAll(idColumn, serviceColumn, prixColumn, actionColumn);

        serviceField = new TextField();
        serviceField.setPromptText("Service");

        prixField = new TextField();
        prixField.setPromptText("Prix");

        Button addButton = new Button("Add");
        addButton.setOnAction(event -> addService());

        Button previousButton = new Button("Previous");
        previousButton.setOnAction(event -> {
            Home home = new Home();
            home.start(primaryStage);
        });

        VBox leftPane = new VBox(10);
        leftPane.setPadding(new Insets(10));
        leftPane.getChildren().addAll(
                previousButton,
                new Label("Service:"),
                serviceField,
                new Label("Prix:"),
                prixField,
                addButton
        );

        VBox rightPane = new VBox(10);
        rightPane.setPadding(new Insets(10));
        rightPane.getChildren().add(tableView);

        SplitPane splitPane = new SplitPane();
        splitPane.getItems().addAll(leftPane, rightPane);
        splitPane.setDividerPositions(0.2);

        Scene scene = new Scene(splitPane, 800, 600);

        primaryStage.setTitle("CRUD SERVICE Application");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Set the items for the TableView
        tableView.setItems(serviceList);
    }

    private void addService() {
        String service = serviceField.getText();
        String prixText = prixField.getText();

        if (isString(service) && isLong(prixText)) {

            Long prix = Long.parseLong(prixText);

            Service Service = new Service(service, prix);
            serviceController.createService(Service.getId(), service, prix);
            serviceList.add(Service);

            serviceField.clear();
            prixField.clear();

        } else if (!isString(service)) {
            showErrorPopUp("Invalid input", "Service must be a string");
        } else if (!isLong(prixText)) {
            showErrorPopUp("Invalid input", "Prix must be a valid number");
        }
    }

    private void showModifyDialog(Service Service) {
        Stage modifyStage = new Stage();
        modifyStage.setTitle("Modify Services");

        VBox modifyRoot = new VBox(10);
        modifyRoot.setPadding(new Insets(10));

        TextField newServiceField = new TextField();
        newServiceField.setPromptText("New Service");
        newServiceField.setText(Service.getService());

        TextField newPrixField = new TextField();
        newPrixField.setPromptText("New Prix");
        newPrixField.setText(Service.getPrix().toString());

        Button modifyButton = new Button("Modify");
        modifyButton.setOnAction(event -> {
            String newService = newServiceField.getText();
            String newPrix = newPrixField.getText();

            if (isString(newService) && isLong(newPrix)) {
                Long prix = Long.parseLong(newPrix);
                Service.setService(newService);
                Service.setPrix(prix);
                serviceController.updateService( newService, prix, Service.getId());

                modifyStage.close();
                tableView.refresh();
            } else if (!isString(newService)) {
                showErrorPopUp("Invalid input", "Service must be a string");
            } else if (!isLong(newPrix)) {
                showErrorPopUp("Invalid input", "Prix must be a valid number");
            }
        });

        modifyRoot.getChildren().addAll(newServiceField, newPrixField,modifyButton);

        Scene modifyScene = new Scene(modifyRoot, 300, 150);

        modifyStage.setScene(modifyScene);
        modifyStage.show();
    }

    private boolean isString(String text) {
        return text.matches("[a-zA-Z0-9\\p{Punct}\\s]+");
    }

    private boolean isLong(String text) {
        return text.matches("\\d+");
    }

    private void showErrorPopUp(String title, String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}