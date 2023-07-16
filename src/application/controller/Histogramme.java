package application.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import application.service.Connexion;
import javafx.application.Application;
import javafx.stage.Stage;
import java.time.LocalDate;
import java.time.Month;

public class Histogramme extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        // Appel des méthodes
        System.out.println("Hello");
        displayServicePriceSumByMonth();
    }

    public void displayServicePriceSumByMonth() {
        String sqlQuery1 = "SELECT MONTH(dateEntretien) AS moisEntretien, SUM(prix) AS somme_prixEntretien " +
                "FROM service " +
                "JOIN entretien ON service.numService = entretien.numService " +
                "WHERE dateEntretien >= ? AND MONTH(dateEntretien) != MONTH(CURDATE()) " +
                "GROUP BY moisEntretien " +
                "ORDER BY moisEntretien";
        String sqlQuery2 = "SELECT MONTH(dateAchat) AS moisAchat, SUM(prix) AS somme_prixAchat " +
                "FROM achat " +
                "JOIN produit ON achat.numProduit = produit.numProduit " +
                "WHERE dateAchat >= ? AND MONTH(dateAchat) != MONTH(CURDATE()) " +
                "GROUP BY moisAchat " +
                "ORDER BY moisAchat";

        try (Connection conn = Connexion.getConnection()) {
            PreparedStatement statement1 = conn.prepareStatement(sqlQuery1);
            PreparedStatement statement2 = conn.prepareStatement(sqlQuery2);

            LocalDate currentDate1 = LocalDate.now();
            LocalDate fiveMonthsAgo1 = currentDate1.minusMonths(6);

            LocalDate currentDate2 = LocalDate.now();
            LocalDate fiveMonthsAgo2 = currentDate2.minusMonths(6);

            statement1.setDate(1, java.sql.Date.valueOf(fiveMonthsAgo1));
            statement2.setDate(1, java.sql.Date.valueOf(fiveMonthsAgo2));

            ResultSet resultSet1 = statement1.executeQuery();
            ResultSet resultSet2 = statement2.executeQuery();

            while (resultSet1.next() && resultSet2.next()) {
                int monthAchat = resultSet2.getInt("moisAchat");
                double sumPriceAchat = resultSet2.getDouble("somme_prixAchat");
                int monthEntretien = resultSet1.getInt("moisEntretien");
                double sumPriceEntretien = resultSet1.getDouble("somme_prixEntretien");
                Month monthEnum1 = Month.of(monthAchat);
                Month monthEnum2 = Month.of(monthEntretien);
                if (monthEnum1 == monthEnum2) {
                    System.out.println(monthEnum1.toString() + ": " + (sumPriceAchat + sumPriceEntretien));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}