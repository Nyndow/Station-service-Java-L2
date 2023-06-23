package application;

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
import java.time.LocalDate;

public class Histogram {
    private VBox content;

    public VBox getContent() {
        // Create the x-axis (months)
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setCategories(FXCollections.observableArrayList(
                "Month 1", "Month 2", "Month 3", "Month 4", "Month 5"));

        // Create the y-axis (amount of money)
        NumberAxis yAxis = new NumberAxis();

        // Create the bar chart
        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Amount of Money by Month");

        // Prepare the data for the histogram
        XYChart.Series<String, Number> dataSeries = new XYChart.Series<>();
        dataSeries.getData().add(new XYChart.Data<>("Month 1", getAmountOfMoneyForMonth(LocalDate.now().minusMonths(4))));
        dataSeries.getData().add(new XYChart.Data<>("Month 2", getAmountOfMoneyForMonth(LocalDate.now().minusMonths(3))));
        dataSeries.getData().add(new XYChart.Data<>("Month 3", getAmountOfMoneyForMonth(LocalDate.now().minusMonths(2))));
        dataSeries.getData().add(new XYChart.Data<>("Month 4", getAmountOfMoneyForMonth(LocalDate.now().minusMonths(1))));
        dataSeries.getData().add(new XYChart.Data<>("Month 5", getAmountOfMoneyForMonth(LocalDate.now())));

        // Add the data series to the chart
        barChart.getData().add(dataSeries);

        // Create an HBox and add the barChart to it
        HBox hbox = new HBox(barChart);

        content = new VBox(10);
        content.setPadding(new Insets(10));
        content.getChildren().add(hbox);

        return content;
    }

    private double getAmountOfMoneyForMonth(LocalDate month) {
        // Example data for demonstration purposes
        // Replace this method with your actual logic to retrieve the amount of money for a given month

        // Example data for the last 5 months (related to the current month)
        double[] amountData = {1200.0, 2500.0, 1800.0, 3200.0, 5000.0};

        // Get the month difference between the current month and the target month
        int monthDifference = LocalDate.now().getMonthValue() - month.getMonthValue();

        // Return the amount of money for the corresponding month
        if (monthDifference >= 0 && monthDifference < amountData.length) {
            return amountData[monthDifference];
        } else {
            return 0.0; // Default value if data is not available
        }
    }
}