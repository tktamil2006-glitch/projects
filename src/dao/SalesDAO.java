package dao;

import model.CartItem;
import model.Sale;
import model.SaleItem;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SalesDAO {

    public int saveSaleTransaction(Sale sale, List<CartItem> items) throws SQLException {
        String insertSaleSql = "INSERT INTO sales (customer_id, sale_date, total_amount, payment_mode) VALUES (?, ?, ?, ?)";
        String insertItemSql = "INSERT INTO sale_items (sale_id, product_id, quantity, price, subtotal) VALUES (?, ?, ?, ?, ?)";
        String updateStockSql = "UPDATE products SET stock_quantity = stock_quantity - ? WHERE product_id = ? AND stock_quantity >= ?";
        String insertHistorySql = "INSERT INTO stock_history (product_id, change_type, quantity, change_date) VALUES (?, 'SALE', ?, ?)";

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false); // Start Transaction

            int generatedSaleId;
            try (PreparedStatement salePs = conn.prepareStatement(insertSaleSql, Statement.RETURN_GENERATED_KEYS)) {
                salePs.setInt(1, sale.getCustomerId());
                salePs.setDate(2, sale.getSaleDate());
                salePs.setDouble(3, sale.getTotalAmount());
                salePs.setString(4, sale.getPaymentMode());
                salePs.executeUpdate();

                try (ResultSet keys = salePs.getGeneratedKeys()) {
                    if (keys.next()) {
                        generatedSaleId = keys.getInt(1);
                        sale.setSaleId(generatedSaleId);
                    } else {
                        throw new SQLException("Failed to generate Sale ID.");
                    }
                }
            }

            try (PreparedStatement itemPs = conn.prepareStatement(insertItemSql);
                 PreparedStatement stockPs = conn.prepareStatement(updateStockSql);
                 PreparedStatement histPs = conn.prepareStatement(insertHistorySql)) {

                for (CartItem item : items) {
                    int prodId = item.getProduct().getProductId();
                    int qty = item.getQuantity();
                    double price = item.getProduct().getPrice();
                    double subtotal = item.getSubtotal();

                    // 1. Insert Sale Item
                    itemPs.setInt(1, generatedSaleId);
                    itemPs.setInt(2, prodId);
                    itemPs.setInt(3, qty);
                    itemPs.setDouble(4, price);
                    itemPs.setDouble(5, subtotal);
                    itemPs.executeUpdate();

                    // 2. Deduct Stock safely
                    stockPs.setInt(1, qty);
                    stockPs.setInt(2, prodId);
                    stockPs.setInt(3, qty);
                    int updatedRows = stockPs.executeUpdate();
                    if (updatedRows == 0) {
                        throw new SQLException("Insufficient stock in database for product: " + item.getProduct().getProductName());
                    }

                    // 3. Log Stock History
                    histPs.setInt(1, prodId);
                    histPs.setInt(2, qty);
                    histPs.setDate(3, sale.getSaleDate());
                    histPs.executeUpdate();
                }
            }

            conn.commit(); // Commit all operations atomically
            return generatedSaleId;

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback(); // Roll back on any failure
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public LinkedHashMap<Integer, Sale> getAllSales() throws SQLException {
        LinkedHashMap<Integer, Sale> salesMap = new LinkedHashMap<>();
        String sql = "SELECT s.sale_id, s.customer_id, c.customer_name, s.sale_date, s.total_amount, s.payment_mode " +
                     "FROM sales s JOIN customers c ON s.customer_id = c.customer_id ORDER BY s.sale_id ASC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Sale sale = new Sale(
                        rs.getInt("sale_id"),
                        rs.getInt("customer_id"),
                        rs.getString("customer_name"),
                        rs.getDate("sale_date"),
                        rs.getDouble("total_amount"),
                        rs.getString("payment_mode")
                );
                salesMap.put(sale.getSaleId(), sale);
            }
        }
        return salesMap;
    }

    public List<SaleItem> getSaleItemsBySaleId(int saleId) throws SQLException {
        List<SaleItem> items = new ArrayList<>();
        String sql = "SELECT si.sale_item_id, si.sale_id, si.product_id, p.product_name, si.quantity, si.price, si.subtotal " +
                     "FROM sale_items si JOIN products p ON si.product_id = p.product_id WHERE si.sale_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, saleId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    items.add(new SaleItem(
                            rs.getInt("sale_item_id"),
                            rs.getInt("sale_id"),
                            rs.getInt("product_id"),
                            rs.getString("product_name"),
                            rs.getInt("quantity"),
                            rs.getDouble("price"),
                            rs.getDouble("subtotal")
                    ));
                }
            }
        }
        return items;
    }

    public Map<String, Integer> getProductSalesQuantities() throws SQLException {
        Map<String, Integer> productSales = new LinkedHashMap<>();
        String sql = "SELECT p.product_name, COALESCE(SUM(si.quantity), 0) AS total_sold " +
                     "FROM products p LEFT JOIN sale_items si ON p.product_id = si.product_id " +
                     "GROUP BY p.product_id, p.product_name ORDER BY total_sold DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                productSales.put(rs.getString("product_name"), rs.getInt("total_sold"));
            }
        }
        return productSales;
    }
}