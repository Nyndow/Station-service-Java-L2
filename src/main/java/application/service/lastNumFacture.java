package application.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class lastNumFacture {

    public static Long lastFacture()
    {
        try (Connection connection = Connexion.getConnection()) {
            String query = "SELECT MAX(numFacture) AS max_numeric_value FROM entretien";
            try (PreparedStatement statement = connection.prepareStatement(query);
                 ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    Long lastNumFacture = resultSet.getLong("max_numeric_value");
                    return lastNumFacture;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
