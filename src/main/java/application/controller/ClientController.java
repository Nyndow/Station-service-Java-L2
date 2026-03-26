package application.controller;

import application.service.Connexion;
import application.model.Client;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClientController {

    private static final String INSERT_CLIENT_QUERY = "INSERT INTO client (numClient, nomClient) VALUES (?, ?)";
    private static final String SELECT_ALL_CLIENTS_QUERY = "SELECT * FROM client";
    private static final String SELECT_CLIENT_BY_ID_QUERY = "SELECT nomClient FROM client WHERE numClient = ?";
    private static final String UPDATE_CLIENT_QUERY = "UPDATE client SET nomClient = ? WHERE numClient = ?";
    private static final String DELETE_CLIENT_QUERY = "DELETE FROM client WHERE numClient = ?";
    private static final String SEARCH_CLIENT_QUERY = "SELECT * FROM client WHERE numClient LIKE ?";

    /**
     * Creates a new client in the database.
     *
     * @param numClient The client ID.
     * @param nomClient The client name.
     */
    public void createClient(String numClient, String nomClient) {
        try (Connection connection = Connexion.getConnection();
             PreparedStatement statement = connection.prepareStatement(INSERT_CLIENT_QUERY)) {
            statement.setString(1, numClient);
            statement.setString(2, nomClient);
            statement.executeUpdate();
        } catch (SQLException e) {
            // TODO: Replace with proper logging
            e.printStackTrace();
        }
    }

    /**
     * Retrieves all clients from the database.
     *
     * @return A list of all clients, or an empty list if an error occurs.
     */
    public List<Client> readClient() {
        try (Connection connection = Connexion.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_ALL_CLIENTS_QUERY);
             ResultSet resultSet = statement.executeQuery()) {

            List<Client> clientList = new ArrayList<>();

            while (resultSet.next()) {
                String numClient = resultSet.getString("numClient");
                String nomClient = resultSet.getString("nomClient");

                Client client = new Client(numClient, nomClient);
                clientList.add(client);
            }
            return clientList;
        } catch (SQLException e) {
            // TODO: Replace with proper logging
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    /**
     * Verifies if a client exists by ID.
     *
     * @param numClient The client ID to check.
     * @return true if the client exists, false otherwise.
     */
    public boolean verifyExistance(String numClient) {
        try (Connection connection = Connexion.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_CLIENT_BY_ID_QUERY)) {
            statement.setString(1, numClient);
            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next();
            }
        } catch (SQLException e) {
            // TODO: Replace with proper logging
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Retrieves the name of a client by ID.
     *
     * @param numClient The client ID.
     * @return The client name, or null if not found or error occurs.
     */
    public String getClient(String numClient) {
        try (Connection connection = Connexion.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_CLIENT_BY_ID_QUERY)) {
            statement.setString(1, numClient);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getString("nomClient");
                }
            }
        } catch (SQLException e) {
            // TODO: Replace with proper logging
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Updates a client's name.
     *
     * @param numClient The client ID.
     * @param nomClient The new client name.
     */
    public void updateClient(String numClient, String nomClient) {
        try (Connection connection = Connexion.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_CLIENT_QUERY)) {
            statement.setString(1, nomClient);
            statement.setString(2, numClient);
            statement.executeUpdate();
        } catch (SQLException e) {
            // TODO: Replace with proper logging
            e.printStackTrace();
        }
    }

    /**
     * Deletes a client by ID.
     *
     * @param numClient The client ID to delete.
     */
    public void deleteClient(String numClient) {
        try (Connection connection = Connexion.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_CLIENT_QUERY)) {
            statement.setString(1, numClient);
            statement.executeUpdate();
        } catch (SQLException e) {
            // TODO: Replace with proper logging
            e.printStackTrace();
        }
    }

    /**
     * Searches for clients by name (partial match).
     *
     * @param nomClient The name to search for.
     * @return A list of matching clients, or an empty list if none found or error occurs.
     */
    public List<Client> RechercheClient(String nomClient) {
        try (Connection connection = Connexion.getConnection();
             PreparedStatement statement = connection.prepareStatement(SEARCH_CLIENT_QUERY)) {
            statement.setString(1, "%" + nomClient + "%");
            try (ResultSet resultSet = statement.executeQuery()) {

                List<Client> clientsTrouve = new ArrayList<>();

                while (resultSet.next()) {
                    String nom = resultSet.getString("nomClient");
                    String id = resultSet.getString("numClient");

                    Client clientTrouve = new Client(id, nom);
                    clientsTrouve.add(clientTrouve);
                }
                return clientsTrouve;
            }
        } catch (SQLException e) {
            // TODO: Replace with proper logging
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
