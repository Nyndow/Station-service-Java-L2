package application.controller;

import application.service.Connexion;
import application.model.Entree;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class EntreeController {
    public void createEntree( String numEntree, String numProduit , Long stockEntree, LocalDate dateEntree) {
        try (Connection connection = Connexion.getConnection()) {
            String query1 = "INSERT INTO entree ( numEntree ,numProduit, stockEntree,dateEntree) VALUES ( ?,?, ?, ?)";
            PreparedStatement statement1 = connection.prepareStatement(query1);
            statement1.setString(1, numEntree);
            statement1.setString(2, numProduit);
            statement1.setLong(3, stockEntree);
            statement1.setDate(4, java.sql.Date.valueOf(dateEntree));
            statement1.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //Lire
    public ArrayList<Entree> readEntree() {
        try (Connection connection = Connexion.getConnection()) {
            String query = "SELECT * FROM entree";
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            ArrayList<Entree> entreeList = new ArrayList<>();
            while (resultSet.next()) {
                String numEntree = resultSet.getString("numEntree");
                String numProduit = resultSet.getString("numProduit");
                Long stockEntree = resultSet.getLong("stockEntree");
                LocalDate dateEntree = resultSet.getDate("dateEntree").toLocalDate();

                Entree entree = new Entree(numEntree, numProduit, dateEntree,stockEntree );
                entreeList.add(entree);
            }

            return entreeList;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    //Mise à jour
    public void updateEntree(String numProduit, Long stockEntree, LocalDate dateEntree, String numEntree) {
        try (Connection connection = Connexion.getConnection()) {
            String query = "UPDATE entree SET numProduit = ?, stockEntree = ?, dateEntree = ? WHERE numEntree = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, numProduit);
            statement.setLong(2, stockEntree);
            statement.setDate(3, java.sql.Date.valueOf(dateEntree));
            statement.setString(4, numEntree);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //Suppression
    public void deleteEntree(String numEntree) {
        try (Connection connection = Connexion.getConnection()) {
            String query = "DELETE FROM entree WHERE numEntree = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, numEntree);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
