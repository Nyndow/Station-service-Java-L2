package application.controller;

import application.service.Connexion;
import application.model.Client;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ClientController {

    public void createClient( String numClient, String nomClient) {
        try (Connection connection = Connexion.getConnection()) {
            String query = "INSERT INTO client ( numClient, nomClient) VALUES (?, ?)";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, numClient);
            statement.setString(2, nomClient);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public ArrayList<Client> readClient() {
        try (Connection connection = Connexion.getConnection()) {
            String query = "SELECT  * FROM client";
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            ArrayList<Client> clientList = new ArrayList<>();

            while (resultSet.next()) {
                String numClient = resultSet.getString("numClient");
                String nomClient = resultSet.getString("nomClient");

                Client client = new Client(numClient, nomClient);
                clientList.add(client);
            }
            return clientList;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean verifyExistance(String numClient) {
        try (Connection connection = Connexion.getConnection()) {
            String query = "SELECT  nomClient FROM client WHERE numClient = ? ";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, numClient);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public String getClient(String numClient) {
        try (Connection connection = Connexion.getConnection()) {
            String query = "SELECT  nomClient FROM client WHERE numClient = ? ";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, numClient);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                String nomClient = resultSet.getString("nomClient");
                return nomClient;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }


    public void updateClient(String numClient, String nomClient) {
        try (Connection connection = Connexion.getConnection()) {
            String query = "UPDATE client SET nomClient = ? WHERE numClient = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, nomClient);
            statement.setString(2, numClient);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteClient(String numClient) {
        try (Connection connection = Connexion.getConnection()) {
            String query = "DELETE FROM client WHERE numClient = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, numClient);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public ArrayList<Client> RechercheClient(String nomClient) {
        try (Connection connection = Connexion.getConnection()) {
            String query1 = "SELECT * FROM client WHERE numClient LIKE ?";
            PreparedStatement statement1 = connection.prepareStatement(query1);
            statement1.setString(1, "%" + nomClient + "%");
            ResultSet resultSet = statement1.executeQuery();

            ArrayList<Client> clientsTrouve = new ArrayList<>();

            while (resultSet.next()) {
                String nom = resultSet.getString("nomClient");
                String id = resultSet.getString("numClient");

                Client clientTrouve = new Client(id, nom);
                clientsTrouve.add(clientTrouve);
            }
            return clientsTrouve;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }



}
