package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import Entity.Client;

public class ClientDAOImpl implements ClientDAO {
    private Connection connection = Connexion.getInstance();

    public ClientDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void addClient(Client client) {
        String sql = "INSERT INTO clients (CIN, first_name, last_name, phone_number, join_date) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement something = connection.prepareStatement(sql)) {
            something.setInt(1, client.getCin());
            something.setString(2, client.getFirstName());
            something.setString(3, client.getLastName());
            something.setInt(4, client.getPhoneNumber());
            something.setDate(5, Date.valueOf(client.getJoinDate()));
            something.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error adding client: " + e.getMessage());
        }
    }

    @Override
    public Client getClientByCIN(int CIN) {
        String sql = "SELECT * FROM clients WHERE CIN = ?";
        try (PreparedStatement something = connection.prepareStatement(sql)) {
            something.setInt(1, CIN);
            ResultSet rs = something.executeQuery();
            if (rs.next()) {
                return new Client(
                        rs.getInt("CIN"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getInt("phone_number"),
                        rs.getDate("join_date").toLocalDate());
            }
        } catch (SQLException e) {
            System.err.println("Error fetching client: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Client> getAllClients() {
        List<Client> clients = new ArrayList<>();
        String sql = "SELECT * FROM clients";
        try (Statement something = connection.createStatement();
                ResultSet rs = something.executeQuery(sql)) {
            while (rs.next()) {
                clients.add(new Client(
                        rs.getInt("CIN"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getInt("phone_number"),
                        rs.getDate("join_date").toLocalDate()));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching clients: " + e.getMessage());
        }
        return clients;
    }

    @Override
    public void updateClient(Client client) {
        String sql = "UPDATE clients SET first_name = ?, last_name = ?, phone_number = ?, join_date = ? WHERE CIN = ?";
        try (PreparedStatement something = connection.prepareStatement(sql)) {
            something.setString(1, client.getFirstName());
            something.setString(2, client.getLastName());
            something.setInt(3, client.getPhoneNumber());
            something.setDate(4, Date.valueOf(client.getJoinDate()));
            something.setInt(5, client.getCin());
            something.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error updating client: " + e.getMessage());
        }
    }

    @Override
    public void deleteClient(int CIN) {
        String sql = "DELETE FROM clients WHERE CIN = ?";
        try (PreparedStatement something = connection.prepareStatement(sql)) {
            something.setInt(1, CIN);
            something.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error deleting client: " + e.getMessage());
        }
    }
}
