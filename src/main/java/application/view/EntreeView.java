package application.view;

import application.controller.EntreeController;
import application.model.Entree;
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
import java.time.LocalDate;
import java.util.ArrayList;

@SuppressWarnings("unchecked")
public class EntreeView extends Application {

    private TableView<Entree> tableView;
    private TextField numProdField;
    private DatePicker dateEntreePicker;
    private TextField stockEntreeField;

    private EntreeController entreeController = new EntreeController();
    private ArrayList<Entree> clientList = entreeController.readEntree();
    private ObservableList<Entree> entreeList=FXCollections.observableArrayList(clientList);

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        tableView = new TableView<>();
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Entree, Integer> idColumn = new TableColumn<>("numEntree");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Entree, String> numProdColumn = new TableColumn<>("NumProd");
        numProdColumn.setCellValueFactory(new PropertyValueFactory<>("numProd"));

        TableColumn<Entree, LocalDate> dateEntreeColumn = new TableColumn<>("DateEntree");
        dateEntreeColumn.setCellValueFactory(new PropertyValueFactory<>("dateEntree"));

        TableColumn<Entree, String> stockEntreeColumn = new TableColumn<>("StockEntree");
        stockEntreeColumn.setCellValueFactory(new PropertyValueFactory<>("stockEntree"));

        TableColumn<Entree, Void> actionColumn = new TableColumn<>("Buttons");

        Callback<TableColumn<Entree, Void>, TableCell<Entree, Void>> cellFactory = param -> {
            final TableCell<Entree, Void> cell = new TableCell<>() {
                private final Button deleteButton = new Button("Delete");
                private final Button modifyButton = new Button("Modify");

                {
                    deleteButton.setOnAction(event -> {
                        Entree entree = getTableView().getItems().get(getIndex());
                        entreeController.deleteEntree(entree.getId());
                        entreeList.remove(entree);
                    });

                    deleteButton.setText("Delete");

                    modifyButton.setOnAction(event -> {
                        Entree entree = getTableView().getItems().get(getIndex());
                        showModifyDialog(entree);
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

        tableView.getColumns().addAll(idColumn, numProdColumn, stockEntreeColumn, dateEntreeColumn, actionColumn);

        numProdField = new TextField();
        numProdField.setPromptText("Numero Produit");

        stockEntreeField = new TextField();
        stockEntreeField.setPromptText("Stock Entree");

        dateEntreePicker = new DatePicker();
        dateEntreePicker.setPromptText("DateEntree");

        Button addButton = new Button("Add");
        addButton.setOnAction(event -> addEntree());

        Button previousButton = new Button("Previous");
        previousButton.setOnAction(event -> {
            Home home = new Home();
            home.start(primaryStage);
        });

        VBox leftPane = new VBox(10);
        leftPane.setPadding(new Insets(10));
        leftPane.getChildren().addAll(previousButton, new Label("NumProduit:"), numProdField,
                new Label("StockEntree:"), stockEntreeField, new Label("DateEntree:"), dateEntreePicker, addButton);

        VBox rightPane = new VBox(10);
        rightPane.setPadding(new Insets(10));
        rightPane.getChildren().add(tableView);

        SplitPane splitPane = new SplitPane();
        splitPane.getItems().addAll(leftPane, rightPane);
        splitPane.setDividerPositions(0.2);

        Scene scene = new Scene(splitPane, 800, 600);

        primaryStage.setTitle("CRUD ENTREE Application");
        primaryStage.setScene(scene);
        primaryStage.show();

        tableView.setItems(entreeList);
    }

    private void addEntree() {
        String numProd = numProdField.getText();
        String stockEntreeText = stockEntreeField.getText();
        LocalDate dateEntree = dateEntreePicker.getValue();

        if (isString(numProd) && isLong(stockEntreeText) && dateEntree != null) {
            Long stockEntree = Long.parseLong(stockEntreeText);
            Entree entree = new Entree(numProd, dateEntree, stockEntree);
            entreeController.createEntree( entree.getId(), numProd , stockEntree, dateEntree);
            entreeList.add(entree);

            numProdField.clear();
            stockEntreeField.clear();
            dateEntreePicker.setValue(null);
        } else if (!isString(numProd) || dateEntree == null) {
            showErrorPopUp("Invalid input", "NumProd or DateEntree not provided");
        } else if (!isLong(stockEntreeText)) {
            showErrorPopUp("Invalid Input", "StockEntree not Long");
        }
    }

    private void showModifyDialog(Entree entree) {
        Stage modifyStage = new Stage();
        modifyStage.setTitle("Modify Entree");

        VBox modifyRoot = new VBox(10);
        modifyRoot.setPadding(new Insets(10));

        TextField newNumProdField = new TextField();
        newNumProdField.setPromptText("New NumProd");
        newNumProdField.setText(entree.getNumProd());

        TextField newStockEntreeField = new TextField();
        newStockEntreeField.setPromptText("New StockEntree");
        newStockEntreeField.setText(entree.getStockEntree().toString());

        DatePicker newDateEntreePicker = new DatePicker();
        newDateEntreePicker.setPromptText("New DateEntree");
        LocalDate localDate = entree.getDateEntree();
        newDateEntreePicker.setValue(localDate);

        Button modifyButton = new Button("Modify");
        modifyButton.setOnAction(event -> {
            String newNumProd = newNumProdField.getText();
            String newStockEntree = newStockEntreeField.getText();
            LocalDate newLocalDate = newDateEntreePicker.getValue();

            if (isString(newNumProd) && isLong(newStockEntree) && newLocalDate != null) {
                Long stockEntree = Long.parseLong(newStockEntree);

                entree.setNumProd(newNumProd);
                entree.setStockEntree(stockEntree);
                entree.setDateEntree(newLocalDate);

                entreeController.updateEntree(newNumProd, stockEntree, newLocalDate, entree.getId());
                modifyStage.close();

                tableView.refresh();
            } else if (!isString(newNumProd) || newLocalDate == null) {
                showErrorPopUp("Invalid input", "NumProd or DateEntree not provided");
            } else if (!isLong(newStockEntree)) {
                showErrorPopUp("Invalid Input", "StockEntree not Long");
            }
        });

        modifyRoot.getChildren().addAll(newNumProdField, newStockEntreeField, newDateEntreePicker, modifyButton);

        Scene modifyScene = new Scene(modifyRoot, 300, 200);
        modifyStage.setScene(modifyScene);
        modifyStage.show();
    }

    private boolean isString(String value) {
        return value != null && !value.isEmpty();
    }

    private boolean isLong(String value) {
        try {
            Long.parseLong(value);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private void showErrorPopUp(String title, String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}