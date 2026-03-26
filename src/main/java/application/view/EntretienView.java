package application.view;

import application.controller.EntretienController;
import application.model.Entretien;
import javafx.application.Application;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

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
public class EntretienView extends Application {

    private TableView<Entretien> tableView;
    private TextField NumServField;
    private TextField ImmatriculationField;
    private TextField NomClientField;
    private TextField NumFactureField;
    private DatePicker DateEntretienField;

    private EntretienController entretienController = new EntretienController();
    private ArrayList<Entretien> clientList = entretienController.readEntretien();
    private ObservableList<Entretien> EntretienList=FXCollections.observableArrayList(clientList);

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        tableView = new TableView<>();
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY); // Allow table columns to adapt their width

        TableColumn<Entretien, Integer> idColumn = new TableColumn<>("numEntr");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Entretien, String> NumServColumn = new TableColumn<>("NumServ");
        NumServColumn.setCellValueFactory(new PropertyValueFactory<>("NumServ"));

        TableColumn<Entretien, String> NumFactureColumn = new TableColumn<>("NumFacture");
        NumFactureColumn.setCellValueFactory(new PropertyValueFactory<>("NumFacture"));

        TableColumn<Entretien, String> ImmatriculationColumn = new TableColumn<>("Immatriculation");
        ImmatriculationColumn.setCellValueFactory(new PropertyValueFactory<>("Immatriculation"));

        TableColumn<Entretien, String> NomClientColumn = new TableColumn<>("NomClient");
        NomClientColumn.setCellValueFactory(new PropertyValueFactory<>("NomClient"));

        TableColumn<Entretien, LocalDate> DateEntretienColumn = new TableColumn<>("DateEntretien");
        DateEntretienColumn.setCellValueFactory(new PropertyValueFactory<>("DateEntretien"));

        TableColumn<Entretien, Void> actionColumn = new TableColumn<>("Buttons");

        Callback<TableColumn<Entretien, Void>, TableCell<Entretien, Void>> cellFactory = param -> {
            final TableCell<Entretien, Void> cell = new TableCell<>() {
                private final Button deleteButton = new Button("Delete");
                private final Button modifyButton = new Button("Modify");

                {
                    deleteButton.setOnAction(event -> {
                        Entretien Entretien = getTableView().getItems().get(getIndex());
                        entretienController.deleteEntretien(Entretien.getId());
                        EntretienList.remove(Entretien);
                    });

                    deleteButton.setText("Delete");

                    modifyButton.setOnAction(event -> {
                        Entretien Entretien = getTableView().getItems().get(getIndex());
                        showModifyDialog(Entretien);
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

        tableView.getColumns().addAll(idColumn , NumServColumn,NumFactureColumn,  ImmatriculationColumn, NomClientColumn,DateEntretienColumn, actionColumn);

        NumServField = new TextField();
        NumServField.setPromptText("NumServ");

        NumFactureField = new TextField();
        NumFactureField.setPromptText("NumFacture");

        ImmatriculationField = new TextField();
        ImmatriculationField.setPromptText("Immatriculation");

        NomClientField = new TextField();
        NomClientField.setPromptText("NomClient");

        DateEntretienField = new DatePicker();
        DateEntretienField.setPromptText("DateEntretien");



        Button addButton = new Button("Add");
        addButton.setOnAction(event -> addEntretien());

        Button previousButton = new Button("Previous");
        previousButton.setOnAction(event -> {
            Home home = new Home();
            home.start(primaryStage);
        });

        VBox leftPane = new VBox(10);
        leftPane.setPadding(new Insets(10));
        leftPane.getChildren().addAll(
                previousButton,
                new Label("NumServ:"),
                NumServField,
                new Label("NumFacture"),
                NumFactureField,
                new Label("Immatriculation:"),
                ImmatriculationField,
                new Label("NomClient:"),
                NomClientField,
                new Label("DateEntretien:"),
                DateEntretienField,

                addButton
        );

        VBox rightPane = new VBox(10);
        rightPane.setPadding(new Insets(10));
        rightPane.getChildren().add(tableView);

        SplitPane splitPane = new SplitPane();
        splitPane.getItems().addAll(leftPane, rightPane);
        splitPane.setDividerPositions(0.2);

        Scene scene = new Scene(splitPane, 800, 600);

        primaryStage.setTitle("CRUD ENTRETIEN Application");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Set the items for the TableView
        tableView.setItems(EntretienList);
    }

    private void addEntretien() {
        String NumServ = NumServField.getText();
        String NumFactureText = NumFactureField.getText();
        String Immatriculation = ImmatriculationField.getText();
        String NomClient = NomClientField.getText();
        LocalDate DateEntretien = DateEntretienField.getValue();

        if (isString(NumServ) && isLong(NumFactureText) && isString(Immatriculation) && isString(NomClient) && (DateEntretien != null)) {

            Long NumFacture = Long.parseLong(NumFactureText);
            Entretien Entretien = new Entretien( NumServ, NumFacture , Immatriculation, NomClient , DateEntretien);
            entretienController.createEntretien(Entretien.getId() ,NumServ, Immatriculation, NomClient, DateEntretien, NumFacture);
            EntretienList.add(Entretien);

            NumServField.clear();
            NumFactureField.clear();
            ImmatriculationField.clear();
            NomClientField.clear();
            DateEntretienField.setValue(null);

        } else if ((!isString(NumServ)) || (!isString(Immatriculation)) || (!isString(NomClient)) || (DateEntretien != null) ) {
            showErrorPopUp("Invalid input", "Some input may not string");
        } else if (!isLong(NumFactureText)) {
            showErrorPopUp("Invalid input", "NumFacture not long/int");
        }


    }

    private void showModifyDialog(Entretien Entretien) {
        Stage modifyStage = new Stage();
        modifyStage.setTitle("Modify Entretiens");

        VBox modifyRoot = new VBox(10);
        modifyRoot.setPadding(new Insets(10));

        TextField newNumServField = new TextField();
        newNumServField.setPromptText("New NumServ");
        newNumServField.setText(Entretien.getNumServ());

        TextField newNumFactureField = new TextField();
        newNumFactureField.setPromptText("New NumFacture");
        newNumFactureField.setText(Entretien.getNumFacture().toString());

        TextField newImmatriculationField = new TextField();
        newImmatriculationField.setPromptText("New Immatriculation");
        newImmatriculationField.setText(Entretien.getImmatriculation().toString());

        TextField newNomClientField = new TextField();
        newNomClientField.setPromptText("New NomClient");
        newNomClientField.setText(Entretien.getNomClient().toString());

        DatePicker newDateEntretienField = new DatePicker();
        newDateEntretienField.setPromptText("New DateEntretien");
        LocalDate localDate = Entretien.getDateEntretien();
        newDateEntretienField.setValue(localDate);

        Button modifyButton = new Button("Modify");

        modifyButton.setOnAction(event -> {
            String newNumServ = newNumServField.getText();
            String newNumFacture = newNumFactureField.getText();
            String newImmatriculation = newImmatriculationField.getText();
            String newNomClient = newNomClientField.getText();
            LocalDate newLocalDate = newDateEntretienField.getValue();

            if (isString(newNumServ) && isLong(newNumFacture) && isString(newImmatriculation) && isString(newNomClient) && newLocalDate != null) {

                Long NumFacture = Long.parseLong(newNumFacture);

                Entretien.setNumServ(newNumServ);
                Entretien.setNumFacture(NumFacture);
                Entretien.setImmatriculation(newImmatriculation);
                Entretien.setNomClient(newNomClient);
                Entretien.setDateEntretien(newLocalDate);

                entretienController.updateEntretien(Entretien.getId() ,newNumServ, newImmatriculation, newNomClient, newLocalDate, NumFacture);


                modifyStage.close();

                tableView.refresh();

            } else if ((!isString(newNumServ)) || (!isString(newImmatriculation)) || (!isString(newNomClient)) || newLocalDate != null ) {
                showErrorPopUp("Invalid input", "Some input may not string");
            }

            else if (!isLong(newNumFacture)) {
                showErrorPopUp("Invalid input", "NumFacture not long or int");
            }
        });

        modifyRoot.getChildren().addAll(newNumServField, newNumFactureField, newImmatriculationField, newNomClientField,newDateEntretienField, modifyButton);

        Scene modifyScene = new Scene(modifyRoot, 400, 350);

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
