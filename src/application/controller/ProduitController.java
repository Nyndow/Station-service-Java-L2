package application.controller;

import application.service.Connexion;
import application.model.Produit;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProduitController {
    public void createProduit( String numProduit, String design , Long stock,Long prix) {
        try (Connection connection = Connexion.getConnection()) {
            String query = "INSERT INTO produit ( numProduit, design, stock, prix) VALUES (?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, numProduit);
            statement.setString(2, design);
            statement.setLong(3, stock);
            statement.setLong(4, prix);
            statement.executeUpdate();

            System.out.println("Produit ajouté");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //Lire
    public ArrayList<Produit> readProduit() {
        try (Connection connection = Connexion.getConnection()) {
            String query = "SELECT  * FROM produit";
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            ArrayList<Produit> produitList = new ArrayList<>();

            while (resultSet.next()) {
                String numProduit = resultSet.getString("numProduit");
                String design = resultSet.getString("design");
                Long stock = resultSet.getLong("stock");
                Long prix = resultSet.getLong("prix");

                Produit produit = new Produit(numProduit,design, stock , prix);
                produitList.add(produit);
            }
            return produitList;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    //Mise à jour
    public void updateProduit(String design, Long stock,Long prix, String numProduit) {
        try (Connection connection = Connexion.getConnection()) {
            String query = "UPDATE produit SET design = ?, stock = ?, prix = ? WHERE numProduit = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, design);
            statement.setLong(2, stock);
            statement.setLong(3, prix);
            statement.setString(4, numProduit);
            statement.executeUpdate();

            System.out.println("Update de produit");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //Suppression
    public void deleteProduit(String numProduit) {
        try (Connection connection = Connexion.getConnection()) {
            String query = "DELETE FROM produit WHERE numProduit = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, numProduit);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Produit> Signal() {
        try (Connection connection = Connexion.getConnection()) {
            String query = "SELECT * FROM produit WHERE stock < 10";
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            ArrayList<Produit> produits10 = new ArrayList<>();
            while (resultSet.next()) {
                String numProduit = resultSet.getString("numProduit");
                String design = resultSet.getString("design");
                int stockTest = resultSet.getInt("stock");
                int prixTest = resultSet.getInt("prix");
                Long stock = new Long(stockTest);
                Long prix = new Long(prixTest);

                Produit produit10 = new Produit(numProduit, design, stock, prix);
                produits10.add(produit10);
            }
            return produits10;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
