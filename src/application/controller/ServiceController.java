package application.controller;

import application.service.Connexion;
import application.model.Service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ServiceController {
    public void createService( String numService, String service, Long prix) {
        try (Connection connection = Connexion.getConnection()) {
            String query = "INSERT INTO service (numService, service, prix) VALUES (?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, numService);
            statement.setString(2, service);
            statement.setLong(3, prix);

            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //Lire
    public ArrayList<Service> readService() {
        try (Connection connection = Connexion.getConnection()) {
            String query = "SELECT * FROM service ";
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            ArrayList<Service> serviceList = new ArrayList<>();
            while (resultSet.next()) {
                String numServ = resultSet.getString("numService");
                String serviceName = resultSet.getString("service");
                Long prix = resultSet.getLong("prix");

                Service service = new Service(numServ, serviceName, prix);
                serviceList.add(service);
            }
            return  serviceList;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    //Mise à jour
    public void updateService( String service, Long prix, String numServ) {
        try (Connection connection = Connexion.getConnection()) {
            String query = "UPDATE service SET service = ?, prix = ? WHERE numService = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, service);
            statement.setLong(2, prix);
            statement.setString(3, numServ);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //Suppression
    public void deleteService(String numServ) {
        try (Connection connection = Connexion.getConnection()) {
            String query = "DELETE FROM service WHERE numService = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, numServ);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
