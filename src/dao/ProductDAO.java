package dao;

import model.Product;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;

public class ProductDAO {

    public boolean insertProduct(Product product) throws SQLException {
        String insertProductSql = "INSERT INTO products (product_name, category, price, stock_quantity, supplier) VALUES (?, ?, ?, ?, ?)";
        String insertHistorySql = "INSERT INTO stock_history (product_id, change_type, quantity, change_date) VALUES (?, 'STOCK_IN', ?, CURDATE())";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(insertProductSql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, product.getProductName());
                ps.setString(2, product.getCategory());
                ps.setDouble(3, product.getPrice());
                ps.setInt(4, product.getStockQuantity());
                ps.setString(5, product.getSupplier());

                int rows = ps.executeUpdate();
                if (rows > 0 && product.getStockQuantity() > 0) {
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (keys.next()) {
                            int newProductId = keys.getInt(1);
                            try (PreparedStatement hps = conn.prepareStatement(insertHistorySql)) {
                                hps.setInt(1, newProductId);
                                hps.setInt(2, product.getStockQuantity());
                                hps.executeUpdate();
                            }
                        }
                    }
                }
                conn.commit();
                return rows > 0;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    public ArrayList<Product> getAllProducts() throws SQLException {
        ArrayList<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM products ORDER BY product_id";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Product(
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getInt("stock_quantity"),
                        rs.getString("supplier")
                ));
            }
        }
        return list;
    }

    public boolean updateProductPrice(int productId, double newPrice) throws SQLException {
        String sql = "UPDATE products SET price = ? WHERE product_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, newPrice);
            ps.setInt(2, productId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateProductStock(int productId, int newStock) throws SQLException {
        String sql = "UPDATE products SET stock_quantity = ? WHERE product_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, newStock);
            ps.setInt(2, productId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean hasSalesReferences(int productId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM sale_items WHERE product_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, productId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    public boolean deleteProduct(int productId) throws SQLException {
        String deleteHistory = "DELETE FROM stock_history WHERE product_id = ?";
        String deleteProd = "DELETE FROM products WHERE product_id = ?";
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps1 = conn.prepareStatement(deleteHistory);
                 PreparedStatement ps2 = conn.prepareStatement(deleteProd)) {
                ps1.setInt(1, productId);
                ps1.executeUpdate();

                ps2.setInt(1, productId);
                int rows = ps2.executeUpdate();
                conn.commit();
                return rows > 0;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }
}