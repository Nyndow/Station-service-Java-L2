package application.view;

import application.controller.AchatController;
import application.model.Achat;
import javafx.application.Application;
import java.time.LocalDate;
import java.util.ArrayList;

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

@SuppressWarnings("unchecked")
public class AchatView extends Application {

    private TableView<Achat> tableView;
    private TextField NumProdField;
    private TextField NomClientField;
    private TextField NbrLitreField;
    private DatePicker DateAchatPicker;
    private AchatController achatController = new AchatController();
    private ArrayList<Achat> clientList = achatController.readAchat();
    private ObservableList<Achat> AchatList=FXCollections.observableArrayList(clientList);

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        tableView = new TableView<>();
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY); // Allow table columns to adapt their width

        TableColumn<Achat, Integer> idColumn = new TableColumn<>("numAchat");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Achat, String> NumProdColumn = new TableColumn<>("NumProd");
        NumProdColumn.setCellValueFactory(new PropertyValueFactory<>("NumProd"));

        TableColumn<Achat, String> NomClientColumn = new TableColumn<>("NomClient");
        NomClientColumn.setCellValueFactory(new PropertyValueFactory<>("NomClient"));

        TableColumn<Achat, String> NbrLitreColumn = new TableColumn<>("NbrLitre");
        NbrLitreColumn.setCellValueFactory(new PropertyValueFactory<>("NbrLitre"));

        TableColumn<Achat, LocalDate> DateAchatColumn = new TableColumn<>("DateAchat");
        DateAchatColumn.setCellValueFactory(new PropertyValueFactory<>("DateAchat"));

        TableColumn<Achat, Void> actionColumn = new TableColumn<>("Buttons");

        Callback<TableColumn<Achat, Void>, TableCell<Achat, Void>> cellFactory = param -> {
            final TableCell<Achat, Void> cell = new TableCell<>() {
                private final Button deleteButton = new Button("Delete");
                private final Button modifyButton = new Button("Modify");

                {
                    deleteButton.setOnAction(event -> {
                        Achat Achat = getTableView().getItems().get(getIndex());
                        achatController.deleteAchat(Achat.getId());
                        AchatList.remove(Achat);
                    });

                    deleteButton.setText("Delete");

                    modifyButton.setOnAction(event -> {
                        Achat Achat = getTableView().getItems().get(getIndex());
                        showModifyDialog(Achat);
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

        tableView.getColumns().addAll(idColumn , NumProdColumn, NomClientColumn, NbrLitreColumn, DateAchatColumn, actionColumn);

        NumProdField = new TextField();
        NumProdField.setPromptText("NumProd");

        NomClientField = new TextField();
        NomClientField.setPromptText("NomClient");

        NbrLitreField = new TextField();
        NbrLitreField.setPromptText("NbrLitre");

        DateAchatPicker = new DatePicker();
        DateAchatPicker.setPromptText("DateAchat");



        Button addButton = new Button("Add");
        addButton.setOnAction(event -> addAchat());

        Button previousButton = new Button("Previous");
        previousButton.setOnAction(event -> {
            Home home = new Home();
            home.start(primaryStage);
        });

        VBox leftPane = new VBox(10);
        leftPane.setPadding(new Insets(10));
        leftPane.getChildren().addAll(
                previousButton,
                new Label("NumProduit:"),
                NumProdField,
                new Label("NomClient:"),
                NomClientField,
                new Label("NbrLitre:"),
                NbrLitreField,
                new Label("DateAchat:"),
                DateAchatPicker,

                addButton
        );

        VBox rightPane = new VBox(10);
        rightPane.setPadding(new Insets(10));
        rightPane.getChildren().add(tableView);

        SplitPane splitPane = new SplitPane();
        splitPane.getItems().addAll(leftPane, rightPane);
        splitPane.setDividerPositions(0.2);

        Scene scene = new Scene(splitPane, 800, 600);

        primaryStage.setTitle("CRUD ACHAT Application");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Set the items for the TableView
        tableView.setItems(AchatList);
    }

    private void addAchat() {
        String NumProd = NumProdField.getText();
        String NomClient = NomClientField.getText();
        String NbrLitreText = NbrLitreField.getText();
        LocalDate DateAchat = DateAchatPicker.getValue();

        if (isString(NumProd) && isString(NomClient) && (DateAchat != null) && isLong(NbrLitreText)) {

            Long NbrLitre = Long.parseLong(NbrLitreText);

            Achat Achat = new Achat( NumProd, NomClient, DateAchat , NbrLitre);
            achatController.createAchat(Achat.getId(),NumProd, NomClient, NbrLitre, DateAchat);
            AchatList.add(Achat);

            NumProdField.clear();
            NomClientField.clear();
            NbrLitreField.clear();
            DateAchatPicker.setValue(null);

        } else if ((!isString(NumProd)) || (!isString(NomClient)) || ( DateAchat == null) ) {
            showErrorPopUp("Invalid input", "NumProd , NomClient or DateAchat not string");
        }

        else if (!isLong(NbrLitreText)) {
            showErrorPopUp("Invalid Input" , "NbrLitre not Long or int");
        }
    }

    private void showModifyDialog(Achat achat) {
        Stage modifyStage = new Stage();
        modifyStage.setTitle("Modify Achats");

        VBox modifyRoot = new VBox(10);
        modifyRoot.setPadding(new Insets(10));

        TextField newNumProdField = new TextField();
        newNumProdField.setPromptText("New NumProd");
        newNumProdField.setText(achat.getNumProd());

        TextField newNomClientField = new TextField();
        newNomClientField.setPromptText("New NomClient");
        newNomClientField.setText(achat.getNomClient().toString());

        TextField newNbrLitreField = new TextField();
        newNbrLitreField.setPromptText("New NbrLitre");
        newNbrLitreField.setText(achat.getNbrLitre().toString());

        DatePicker newDateAchatPicker = new DatePicker();
        newDateAchatPicker.setPromptText("New DateAchat");
        LocalDate localDate = achat.getDateAchat();
        newDateAchatPicker.setValue(localDate);

        Button modifyButton = new Button("Modify");
        modifyButton.setOnAction(event -> {
            String newNumProd = newNumProdField.getText();
            String newNomClient = newNomClientField.getText();
            String newNbrLitre = newNbrLitreField.getText();
            LocalDate newLocalDate = newDateAchatPicker.getValue();

            if (isString(newNumProd) && isString(newNomClient) && newLocalDate != null && isLong(newNbrLitre)) {
                Long nbrLitre = Long.parseLong(newNbrLitre);
                achat.setNumProd(newNumProd);
                achat.setNomClient(newNomClient);
                achat.setNbrLitre(nbrLitre);
                achat.setDateAchat(newLocalDate);

                achatController.updateAchat(achat.getId(), newNumProd, newNomClient, nbrLitre, newLocalDate);

                modifyStage.close();

                tableView.refresh();
            } else if (!isString(newNumProd) || !isString(newNomClient) || newLocalDate == null) {
                showErrorPopUp("Invalid input", "NumProd, NomClient, or DateAchat not valid");
            } else if (!isLong(newNbrLitre)) {
                showErrorPopUp("Invalid Input", "NbrLitre not a valid number");
            }
        });

        modifyRoot.getChildren().addAll(newNumProdField, newNomClientField, newNbrLitreField, newDateAchatPicker, modifyButton);

        Scene modifyScene = new Scene(modifyRoot, 300, 200);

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
