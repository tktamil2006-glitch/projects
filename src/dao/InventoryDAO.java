package dao;

import model.StockHistory;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InventoryDAO {

    public boolean addStockTransaction(int productId, int quantityToAdd) throws SQLException {
        String updateSql = "UPDATE products SET stock_quantity = stock_quantity + ? WHERE product_id = ?";
        String historySql = "INSERT INTO stock_history (product_id, change_type, quantity, change_date) VALUES (?, 'STOCK_IN', ?, CURDATE())";

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            try (PreparedStatement ups = conn.prepareStatement(updateSql)) {
                ups.setInt(1, quantityToAdd);
                ups.setInt(2, productId);
                if (ups.executeUpdate() == 0) {
                    throw new SQLException("Product ID not found.");
                }
            }

            try (PreparedStatement hps = conn.prepareStatement(historySql)) {
                hps.setInt(1, productId);
                hps.setInt(2, quantityToAdd);
                hps.executeUpdate();
            }

            conn.commit();
            return true;
        } catch (SQLException e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
            }
        }
    }

    public List<StockHistory> getAllStockHistory() throws SQLException {
        List<StockHistory> historyList = new ArrayList<>();
        String sql = "SELECT sh.history_id, sh.product_id, p.product_name, sh.change_type, sh.quantity, sh.change_date " +
                     "FROM stock_history sh JOIN products p ON sh.product_id = p.product_id ORDER BY sh.history_id DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                historyList.add(new StockHistory(
                        rs.getInt("history_id"),
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getString("change_type"),
                        rs.getInt("quantity"),
                        rs.getDate("change_date")
                ));
            }
        }
        return historyList;
    }
}