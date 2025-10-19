package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import Entity.Product;

public class ProductDAOImpl implements ProductDAO {
    private Connection connection = Connexion.getInstance();

    public ProductDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void addProduct(Product product) {
        String sql = "INSERT INTO products (name, description, price, stock) VALUES (?, ?, ?, ?)";
        try (PreparedStatement something = connection.prepareStatement(sql)) {
            something.setString(1, product.getName());
            something.setString(2, product.getDescription());
            something.setDouble(3, product.getPrice());
            something.setInt(4, product.getStock());
            something.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error adding product: " + e.getMessage());
        }
    }

    @Override
    public Product getProductById(int id) {
        String sql = "SELECT * FROM products WHERE id = ?";
        try (PreparedStatement something = connection.prepareStatement(sql)) {
            something.setInt(1, id);
            ResultSet rs = something.executeQuery();
            if (rs.next()) {
                return new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getDouble("price"),
                        rs.getInt("stock"));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching product: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products";
        try (Statement something = connection.createStatement();
                ResultSet rs = something.executeQuery(sql)) {
            while (rs.next()) {
                products.add(new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getDouble("price"),
                        rs.getInt("stock")));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching products: " + e.getMessage());
        }
        return products;
    }

    @Override
    public void updateProduct(Product product) {
        String sql = "UPDATE products SET name = ?, description = ?, price = ?, stock = ? WHERE id = ?";
        try (PreparedStatement something = connection.prepareStatement(sql)) {
            something.setString(1, product.getName());
            something.setString(2, product.getDescription());
            something.setDouble(3, product.getPrice());
            something.setInt(4, product.getStock());
            something.setInt(5, product.getId());
            something.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error updating product: " + e.getMessage());
        }
    }

    @Override
    public void deleteProduct(int id) {
        String sql = "DELETE FROM products WHERE id = ?";
        try (PreparedStatement something = connection.prepareStatement(sql)) {
            something.setInt(1, id);
            something.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error deleting product: " + e.getMessage());
        }
    }
}