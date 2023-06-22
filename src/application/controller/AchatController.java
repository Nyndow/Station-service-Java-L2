package application.controller;

import application.service.Connexion;
import application.model.Achat;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class AchatController {
    public void createAchat ( String numAchat, String numProduit, String numClient , Long nbrLitre, LocalDate dateAchat) {
        try (Connection connection = Connexion.getConnection()) {
            String query = "INSERT INTO achat ( numAchat, numProduit ,numClient, nbrLitre,dateAchat) VALUES (?, ?, ?, ?,?)";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, numAchat);
            statement.setString(2, numProduit);
            statement.setString(3, numClient);
            statement.setLong(4, nbrLitre);
            statement.setDate(5, java.sql.Date.valueOf(dateAchat));

            System.out.println("Achat créé");
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //Lire
    public ArrayList<Achat> readAchat() {
        try (Connection connection = Connexion.getConnection()) {
            String query = "SELECT * FROM achat";
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            ArrayList<Achat> achatList = new ArrayList<>();

            while (resultSet.next()) {
                String numAchat = resultSet.getString("numAchat");
                String numProd = resultSet.getString("numProduit");
                String nomClient = resultSet.getString("numClient");
                Long nbrLitre = resultSet.getLong("nbrLitre");
                LocalDate dateAchat = resultSet.getDate("dateAchat").toLocalDate();

                Achat achat = new Achat(numAchat, numProd, nomClient, dateAchat,nbrLitre );
                achatList.add(achat);
            }
            return achatList;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    //Mise à jour
    public void updateAchat(String numAchat, String numProduit, String numClient, Long nbrLitre, LocalDate dateAchat) {
        try (Connection connection = Connexion.getConnection()) {
            String query = "UPDATE achat SET numProduit = ?, numClient = ?, nbrLitre = ?, dateAchat=? WHERE numAchat = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, numProduit);
            statement.setString(2, numClient);
            statement.setLong(3, nbrLitre);
            statement.setDate(4, java.sql.Date.valueOf(dateAchat));
            statement.setString(5, numAchat);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //Suppression
    public void deleteAchat(String numAchat) {
        try (Connection connection = Connexion.getConnection()) {
            String query = "DELETE FROM achat WHERE numAchat = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, numAchat);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
