package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import Entity.Receipt;

public class ReceiptDAOImpl implements ReceiptDAO {
    private Connection connection = Connexion.getInstance();

    public ReceiptDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void addReceipt(Receipt receipt) {
        String sql = "INSERT INTO receipts (id, client_cin, product_id, date, amount) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement something = connection.prepareStatement(sql)) {
            something.setInt(1, receipt.getId());
            something.setInt(2, receipt.getClientCIN());
            something.setInt(3, receipt.getProductId());
            something.setTimestamp(4, Timestamp.valueOf(receipt.getDate()));
            something.setInt(5, receipt.getAmount());
            something.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error adding receipt: " + e.getMessage());
        }
    }

    @Override
    public Receipt getReceiptById(int id) {
        String sql = "SELECT * FROM receipts WHERE id = ?";
        try (PreparedStatement something = connection.prepareStatement(sql)) {
            something.setInt(1, id);
            ResultSet rs = something.executeQuery();
            if (rs.next()) {
                return new Receipt(
                    rs.getInt("id"),
                    rs.getInt("client_cin"),
                    rs.getInt("product_id"),
                    rs.getTimestamp("date").toLocalDateTime(),
                    rs.getInt("amount")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error fetching receipt: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Receipt> getAllReceipts() {
        List<Receipt> receipts = new ArrayList<>();
        String sql = "SELECT * FROM receipts";
        try (Statement something = connection.createStatement();
             ResultSet rs = something.executeQuery(sql)) {
            while (rs.next()) {
                receipts.add(new Receipt(
                    rs.getInt("id"),
                    rs.getInt("client_cin"),
                    rs.getInt("product_id"),
                    rs.getTimestamp("date").toLocalDateTime(),
                    rs.getInt("amount")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching receipts: " + e.getMessage());
        }
        return receipts;
    }

    @Override
    public void deleteReceipt(int id) {
        String sql = "DELETE FROM receipts WHERE id = ?";
        try (PreparedStatement something = connection.prepareStatement(sql)) {
            something.setInt(1, id);
            something.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error deleting receipt: " + e.getMessage());
        }
    }
}
