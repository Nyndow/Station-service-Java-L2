package application.view;

import application.controller.RankingController;
import application.model.RankingEntry;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.chart.*;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.scene.Scene;

import java.util.ArrayList;


public class Ranking extends Application {
    public VBox getContent() {
        RankingController rankingController = new RankingController();
        ArrayList<RankingEntry> clientTest = rankingController.topFiveClient();
        ObservableList<RankingEntry> rankingData = FXCollections.observableArrayList(clientTest);

        // Convert RankingEntry to XYChart.Data
        ObservableList<XYChart.Data<Number, String>> chartData = FXCollections.observableArrayList();
        for (RankingEntry entry : rankingData) {
            chartData.add(new XYChart.Data<>(entry.getPrice(), entry.getNameOrMonth()));
        }

        // Create a series for the ranking chart
        XYChart.Series<Number, String> series = new XYChart.Series<>();
        series.setData(chartData);

        // Create a bar chart for the ranking
        NumberAxis xAxis = new NumberAxis();
        CategoryAxis yAxis = new CategoryAxis();
        BarChart<Number, String> rankingChart = new BarChart<>(xAxis, yAxis);
        rankingChart.getData().add(series);

        // Customize the chart appearance
        rankingChart.setTitle("Top 5 Clients");
        rankingChart.setLegendVisible(false);

        // Customize the appearance of the ranking blocks (bars)
        for (XYChart.Data<Number, String> data : series.getData()) {
            Node bar = data.getNode();
            bar.setStyle("-fx-bar-fill: blue; -fx-bar-width: 1px;");
        }

        // Create a VBox layout and add the ranking chart to it
        VBox layout = new VBox();
        layout.setSpacing(10);
        layout.setPadding(new Insets(10));
        layout.getChildren().addAll(new Label("Gas Station Ranking"), rankingChart);

        return layout;
    }

    @Override
    public void start(Stage primaryStage) {
        VBox content = getContent();

        // Create a scene with the content
        Scene scene = new Scene(content, 800, 600);

        // Set the scene on the primary stage and show the stage
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}