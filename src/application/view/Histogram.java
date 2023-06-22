package application.view;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.layout.HBox;

public class Histogram {
    private VBox content;

    public VBox getContent() {

        // Create the x-axis (months)
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setCategories(FXCollections.observableArrayList(
                "Month 1", "Month 2", "Month 3", "Month 4", "Month 5"));

        // Create the y-axis (accumulated amount)
        NumberAxis yAxis = new NumberAxis();

        // Create the bar chart
        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Accumulated Amount by Month");

        // Prepare the data for the histogram
        XYChart.Series<String, Number> dataSeries = new XYChart.Series<>();
        dataSeries.getData().add(new XYChart.Data<>("Month 1", 1000));
        dataSeries.getData().add(new XYChart.Data<>("Month 2", 2500));
        dataSeries.getData().add(new XYChart.Data<>("Month 3", 1800));
        dataSeries.getData().add(new XYChart.Data<>("Month 4", 3200));
        dataSeries.getData().add(new XYChart.Data<>("Month 5", 5000));

        // Add the data series to the chart
        barChart.getData().add(dataSeries);

        // Create an HBox and add the barChart to it
        HBox hbox = new HBox(barChart);

        content = new VBox(10);
        content.setPadding(new Insets(10));
        content.getChildren().add(hbox);

        return content;
    }
}