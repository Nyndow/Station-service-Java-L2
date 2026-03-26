package application.controller;

import application.model.RankingEntry;
import application.service.Connexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RankingController {

    // SQL query to get top 5 clients by total spending
    // Combines purchases (achats) and services (entretiens), calculates totals per client,
    // joins with client table, orders by max spent descending, limits to 5
    private static final String TOP_FIVE_CLIENTS_QUERY =
        "SELECT c.nomClient, MAX(total_spent) AS max_spent " +
        "FROM (" +
            "SELECT numClient AS client, SUM(total) AS total_spent " +
            "FROM (" +
                "SELECT a.numClient, (a.nbrLitre * p.prix) AS total " +
                "FROM achat a " +
                "INNER JOIN produit p ON a.numProduit = p.numProduit " +
                "UNION ALL " +
                "SELECT e.numClient, s.prix AS total " +
                "FROM entretien e " +
                "INNER JOIN service s ON e.numService = s.numService" +
            ") AS combined_tables " +
            "GROUP BY numClient" +
        ") AS total_spent_per_client " +
        "INNER JOIN client c ON total_spent_per_client.client = c.numClient " +
        "GROUP BY c.nomClient " +
        "ORDER BY max_spent DESC " +
        "LIMIT 5";

    /**
     * Retrieves the top 5 clients by total spending across purchases and services.
     *
     * @return A list of RankingEntry objects representing the top 5 clients,
     *         or an empty list if an error occurs or no data is found.
     */
    public List<RankingEntry> topFiveClient() {
        try (Connection connection = Connexion.getConnection();
             PreparedStatement statement = connection.prepareStatement(TOP_FIVE_CLIENTS_QUERY);
             ResultSet resultSet = statement.executeQuery()) {

            List<RankingEntry> clientList = new ArrayList<>();

            while (resultSet.next()) {
                String nomClient = resultSet.getString("nomClient");
                Long maxSpent = resultSet.getLong("max_spent");

                RankingEntry client = new RankingEntry(nomClient, maxSpent);
                clientList.add(client);
            }
            return clientList;
        } catch (SQLException e) {
            // TODO: Replace with proper logging framework
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
