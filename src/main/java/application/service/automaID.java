package application.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class automaID {

    public static String idAutoma(String columnName, String tableName, String avant)
    {
        try (Connection connection = Connexion.getConnection()) {
            String query = "SELECT MAX(CAST(SUBSTRING(" + columnName + ", 2) AS UNSIGNED)) AS max_numeric_value FROM " +tableName;
            try (PreparedStatement statement = connection.prepareStatement(query);
                 ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    int max = resultSet.getInt("max_numeric_value");
                    max = max + 1;
                    return avant + Integer.toString(max);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
