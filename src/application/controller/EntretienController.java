package application.controller;

import application.service.Connexion;
import application.model.Entretien;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class EntretienController {
    public void createEntretien (String numEntretien ,String numService, String immatriculation, String numClient, LocalDate dateEntretien, Long numFacture) {
        try (Connection connection = Connexion.getConnection()) {
            String query = "INSERT INTO entretien ( numEntretien, numService, immatriculation ,numClient, numFacture, dateEntretien) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString( 1, numEntretien);
            statement.setString(2, numService);
            statement.setString(3, immatriculation);
            statement.setString(4, numClient);
            statement.setLong(5, numFacture);
            statement.setDate(6, java.sql.Date.valueOf(dateEntretien));
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //Lire
    public ArrayList readEntretien() {
        try (Connection connection = Connexion.getConnection()) {
            String query = "SELECT * FROM entretien";
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            ArrayList<Entretien> entretienList = new ArrayList<>();
            while (resultSet.next()) {
                String numEntr = resultSet.getString("numEntretien");
                String numServ = resultSet.getString("numService");
                String immatriculation_voiture = resultSet.getString("immatriculation");
                String numClient = resultSet.getString("numClient");
                Long numFacture = resultSet.getLong("numFacture");
                LocalDate dateAchat = resultSet.getDate("dateEntretien").toLocalDate();

                Entretien entretien = new Entretien(numEntr, numServ, numFacture, immatriculation_voiture, numClient, dateAchat);
                entretienList.add(entretien);
            }
            return entretienList;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    //Mise à jour
    public void updateEntretien(String numEntretien ,String numService, String immatriculation, String numClient, LocalDate dateEntretien, Long numFacture) {
        try (Connection connection = Connexion.getConnection()) {
            String query = "UPDATE entretien SET numService = ?, immatriculation = ?, numClient = ?, numFacture = ?, dateEntretien=? WHERE numEntretien = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, numService);
            statement.setString(2, immatriculation);
            statement.setString(3, numClient);
            statement.setLong(4, numFacture);
            statement.setDate(5, java.sql.Date.valueOf(dateEntretien));
            statement.setString(6, numEntretien);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //Suppression
    public void deleteEntretien(String numEntr) {
        try (Connection connection = Connexion.getConnection()) {
            String query = "DELETE FROM entretien WHERE numEntretien = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, numEntr);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
