package application;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.Node;


public class Ranking extends Application {
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Gas Station Management");

        // Create a sample data for the ranking
        ObservableList<RankingEntry> rankingData = FXCollections.observableArrayList(
                new RankingEntry("Client A", 10),
                new RankingEntry("Client B", 8),
                new RankingEntry("Client C", 6),
                new RankingEntry("Client D", 4),
                new RankingEntry("Client E", 2)
        );

        // Convert RankingEntry to XYChart.Data
        ObservableList<XYChart.Data<Number, String>> chartData = FXCollections.observableArrayList();
        for (RankingEntry entry : rankingData) {
            chartData.add(new XYChart.Data<>(entry.getPurchaseCount(), entry.getClientName()));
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

        // Create a scene with the layout
        Scene scene = new Scene(layout, 800, 600);

        // Set the scene on the primary stage and show the stage
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

    public static class RankingEntry {
        private String clientName;
        private int purchaseCount;

        public RankingEntry(String clientName, int purchaseCount) {
            this.clientName = clientName;
            this.purchaseCount = purchaseCount;
        }

        public String getClientName() {
            return clientName;
        }

        public int getPurchaseCount() {
            return purchaseCount;
        }
    }
}