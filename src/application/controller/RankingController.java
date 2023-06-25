package application.controller;

import application.model.RankingEntry;
import application.service.Connexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class RankingController {

    public ArrayList<RankingEntry> topFiveClient() {
        try (Connection connection = Connexion.getConnection()) {
            String query = "SELECT c.nomClient, MAX(total_spent) AS max_spent FROM (SELECT numClient AS client, SUM(total) AS total_spent FROM (SELECT a.numClient, (a.nbrLitre * p.prix) AS total FROM achat a INNER JOIN produit p ON a.numProduit = p.numProduit UNION ALL SELECT e.numClient, s.prix AS total FROM entretien e INNER JOIN service s ON e.numService = s.numService) AS combined_tables GROUP BY numClient) AS total_spent_per_client INNER JOIN client c ON total_spent_per_client.client = c.numClient GROUP BY c.nomClient ORDER BY max_spent DESC LIMIT 5";

            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            ArrayList<RankingEntry> clientList = new ArrayList<>();

            while (resultSet.next()) {
                String nomClient = resultSet.getString("nomClient");
                Long maxSpent = resultSet.getLong("max_spent");

                RankingEntry client = new RankingEntry(nomClient, maxSpent);
                clientList.add(client);
            }
            return clientList;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
