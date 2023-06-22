package application.view;

import application.controller.ProduitController;
import application.model.Produit;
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
import javafx.scene.paint.Color;

import java.util.ArrayList;

@SuppressWarnings("unchecked")
public class ProduitView extends Application {

    private TableView<Produit> tableView;
    private TextField DesignationField;
    private TextField PrixProduitField;
    private TextField StockField;

    private ProduitController produitController = new ProduitController();
    private ArrayList<Produit> clientList = produitController.readProduit();
    private ObservableList<Produit> ProduitList=FXCollections.observableArrayList(clientList);

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        tableView = new TableView<>();
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY); // Allow table columns to adapt their width

        TableColumn<Produit, Integer> idColumn = new TableColumn<>("numProd");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Produit, String> DesignationColumn = new TableColumn<>("Designation");
        DesignationColumn.setCellValueFactory(new PropertyValueFactory<>("Designation"));

        TableColumn<Produit, String> PrixProduitColumn = new TableColumn<>("Prix");
        PrixProduitColumn.setCellValueFactory(new PropertyValueFactory<>("PrixProduit"));

        TableColumn<Produit, String> StockColumn = new TableColumn<>("Stock");
        StockColumn.setCellValueFactory(new PropertyValueFactory<>("Stock"));

        TableColumn<Produit, Void> actionColumn = new TableColumn<>("Buttons");

        Callback<TableColumn<Produit, Void>, TableCell<Produit, Void>> cellFactory = param -> {
            final TableCell<Produit, Void> cell = new TableCell<>() {
                private final Button deleteButton = new Button("Delete");
                private final Button modifyButton = new Button("Modify");

                {
                    deleteButton.setOnAction(event -> {
                        Produit Produit = getTableView().getItems().get(getIndex());
                        produitController.deleteProduit(Produit.getId());
                        ProduitList.remove(Produit);
                    });

                    deleteButton.setText("Delete");

                    modifyButton.setOnAction(event -> {
                        Produit Produit = getTableView().getItems().get(getIndex());
                        showModifyDialog(Produit);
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

        tableView.getColumns().addAll(idColumn, DesignationColumn, StockColumn, PrixProduitColumn, actionColumn);

        DesignationField = new TextField();
        DesignationField.setPromptText("Designation");

        StockField = new TextField();
        StockField.setPromptText("Stock");

        PrixProduitField = new TextField();
        PrixProduitField.setPromptText("Prix");

        Button addButton = new Button("Add");
        addButton.setOnAction(event -> addPerson());

        Button previousButton = new Button("Previous");
        previousButton.setOnAction(event -> {
            Home home = new Home();
            home.start(primaryStage);
        });

        VBox leftPane = new VBox(10);
        leftPane.setPadding(new Insets(10));
        leftPane.getChildren().addAll(
                previousButton,
                new Label("Designation:"),
                DesignationField,
                new Label("Stock:"),
                StockField,
                new Label("Prix:"),
                PrixProduitField,
                addButton
        );

        VBox rightPane = new VBox(10);
        rightPane.setPadding(new Insets(10));
        rightPane.getChildren().add(tableView);

        SplitPane splitPane = new SplitPane();
        splitPane.getItems().addAll(leftPane, rightPane);
        splitPane.setDividerPositions(0.2);

        Scene scene = new Scene(splitPane, 800, 600);

        primaryStage.setTitle("CRUD Application");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Set the items for the TableView
        tableView.setItems(ProduitList);

        // Apply row factory to change row colors based on Stock value
        tableView.setRowFactory(tv -> new TableRow<Produit>() {
            @Override
            protected void updateItem(Produit item, boolean empty) {
                super.updateItem(item, empty);
                if (item == null || empty) {
                    setStyle("");
                } else {
                    int stock = item.getStock().intValue();
                    if (stock < 10) {
                        setTextFill(Color.RED);
                        setStyle("-fx-background-color: #ffc0cb;");
                    } else {
                        setTextFill(Color.BLACK);
                        setStyle("");
                    }
                }
            }
        });
    }

    private void addPerson() {
        String designation = DesignationField.getText();
        String stockText = StockField.getText();
        String prixProduitText = PrixProduitField.getText();

        if (isString(designation) && isLong(stockText) && isLong(prixProduitText)) {
            Long stock = Long.parseLong(stockText);
            Long prixProduit = Long.parseLong(prixProduitText);

            Produit Produit = new Produit(designation, stock, prixProduit);
            produitController.createProduit(Produit.getId(), designation , stock,prixProduit);
            ProduitList.add(Produit);

            DesignationField.clear();
            StockField.clear();
            PrixProduitField.clear();
        } else if (!isString(designation)) {
            showErrorPopUp("Invalid input", "Designation obligatoirement de type String");
        } else if ((!isLong(stockText) && !isLong(prixProduitText)) || (!isLong(stockText) || !isLong(prixProduitText))) {
            showErrorPopUp("Invalid input", "Stock et Prix ne sont pas des chiffres/nombres");
        }
    }

    private void showModifyDialog(Produit Produit) {
        Stage modifyStage = new Stage();
        modifyStage.setTitle("Modify Person");

        VBox modifyRoot = new VBox(10);
        modifyRoot.setPadding(new Insets(10));

        TextField newDesignationField = new TextField();
        newDesignationField.setPromptText("New Designation");
        newDesignationField.setText(Produit.getDesignation());

        TextField newStockField = new TextField();
        newStockField.setPromptText("New Stock");
        newStockField.setText(Produit.getStock().toString());

        TextField newPrixProduitField = new TextField();
        newPrixProduitField.setPromptText("New Prix");
        newPrixProduitField.setText(Produit.getPrixProduit().toString());

        Button modifyButton = new Button("Modify");
        modifyButton.setOnAction(event -> {
            String newDesignation = newDesignationField.getText();
            String newStock = newStockField.getText();
            String newPrixProduit = newPrixProduitField.getText();

            if (isString(newDesignation) && isLong(newStock) && isLong(newPrixProduit)) {
                Long stock = Long.parseLong(newStock);
                Long prixProduit = Long.parseLong(newPrixProduit);
                Produit.setDesignation(newDesignation);
                Produit.setStock(stock);
                Produit.setPrixProduit(prixProduit);

                produitController.updateProduit(newDesignation, stock, prixProduit, Produit.getId());
                modifyStage.close();

                tableView.refresh();
            } else if (!isString(newDesignation)) {
                showErrorPopUp("Invalid input", "Designation obligatoirement de type String");
            } else if ((!isLong(newStock) && !isLong(newPrixProduit)) || (!isLong(newStock) || !isLong(newPrixProduit))) {
                showErrorPopUp("Invalid input", "Stock et Prix ne sont pas des chiffres/nombres");
            }
        });

        modifyRoot.getChildren().addAll(newDesignationField, newStockField, newPrixProduitField, modifyButton);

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