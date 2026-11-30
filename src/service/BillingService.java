package service;

import dao.SalesDAO;
import interfaces.SalesOperations;
import model.*;
import payment.Payment;

import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;

public class BillingService implements SalesOperations {
    private final SalesDAO salesDAO = new SalesDAO();
    private final ProductService productService;
    private LinkedHashMap<Integer, Sale> salesMap = new LinkedHashMap<>();

    public BillingService(ProductService productService) {
        this.productService = productService;
        syncSales();
    }

    public final void syncSales() {
        try {
            salesMap = salesDAO.getAllSales();
        } catch (SQLException e) {
            System.out.println("Database Sync Error (Sales): " + e.getMessage());
        }
    }

    public LinkedHashMap<Integer, Sale> getSalesMap() {
        return salesMap;
    }

    @Override
    public boolean processCheckout(Customer customer, ShoppingCart cart, Payment payment) {
        if (customer == null) {
            System.out.println("Checkout Failed: Please select a customer first.");
            return false;
        }
        if (cart == null || cart.isEmpty()) {
            System.out.println("Checkout Failed: Shopping cart is empty.");
            return false;
        }

        double totalAmount = cart.calculateTotal();
        Date today = Date.valueOf(LocalDate.now());
        Sale sale = new Sale(customer.getCustomerId(), today, totalAmount, payment.getPaymentMode());
        sale.setCustomerName(customer.getCustomerName());

        try {
            // Polymorphic Payment Execution
            payment.processPayment(totalAmount);

            // Atomic JDBC Transaction (Sales + SaleItems + Stock Deduction + StockHistory)
            int saleId = salesDAO.saveSaleTransaction(sale, cart.getItems());

            // Synchronize Collections
            productService.syncCollections();
            syncSales();

            // Print Receipt
            printReceipt(saleId, customer, cart, totalAmount, payment.getPaymentMode(), today);

            cart.clear();
            return true;
        } catch (SQLException e) {
            System.out.println("Transaction Rolled Back! Checkout Error: " + e.getMessage());
            return false;
        }
    }

    private void printReceipt(int saleId, Customer customer, ShoppingCart cart, double total, String mode, Date date) {
        System.out.println("\n=======================================================");
        System.out.println("               SMART RETAIL STORE RECEIPT              ");
        System.out.println("=======================================================");
        System.out.println("Sale ID      : #" + saleId);
        System.out.println("Date         : " + date);
        System.out.println("Customer     : " + customer.getCustomerName() + " (" + customer.getPhone() + ")");
        System.out.println("Payment Mode : " + mode);
        System.out.println("-------------------------------------------------------");
        System.out.printf("%-26s %-6s %-10s %-10s%n", "Item", "Qty", "Price", "Subtotal");
        System.out.println("-------------------------------------------------------");
        for (CartItem item : cart.getItems()) {
            System.out.printf("%-26s %-6d %-10.2f %-10.2f%n",
                    item.getProduct().getProductName(),
                    item.getQuantity(),
                    item.getProduct().getPrice(),
                    item.getSubtotal());
        }
        System.out.println("-------------------------------------------------------");
        System.out.printf("GRAND TOTAL PAID : Rs.%.2f%n", total);
        System.out.println("=======================================================\n");
    }

    @Override
    public void viewAllSales() {
        syncSales();
        if (salesMap.isEmpty()) {
            System.out.println("No sales records found.");
            return;
        }
        printSaleHeader();
        for (Sale s : salesMap.values()) {
            System.out.println(s);
        }
    }

    @Override
    public void searchSaleById(int saleId) {
        Sale s = salesMap.get(saleId);
        if (s == null) {
            System.out.println("Sale ID " + saleId + " not found.");
            return;
        }
        printSaleHeader();
        System.out.println(s);
        displaySaleItems(saleId);
    }

    public void displaySaleItems(int saleId) {
        try {
            List<SaleItem> items = salesDAO.getSaleItemsBySaleId(saleId);
            if (items.isEmpty()) {
                System.out.println("No items found for Sale ID " + saleId);
                return;
            }
            System.out.println("\n--- Items Included in Sale #" + saleId + " ---");
            System.out.printf("%-6s | %-28s | %-6s | %-10s | %-10s%n",
                    "ProdID", "Product Name", "Qty", "Price", "Subtotal");
            System.out.println("----------------------------------------------------------------------");
            for (SaleItem si : items) {
                System.out.printf("%-6d | %-28s | %-6d | Rs.%-7.2f | Rs.%-7.2f%n",
                        si.getProductId(), si.getProductName(), si.getQuantity(), si.getPrice(), si.getSubtotal());
            }
        } catch (SQLException e) {
            System.out.println("Error loading sale items: " + e.getMessage());
        }
    }

    @Override
    public void viewCustomerSales(int customerId) {
        boolean found = false;
        printSaleHeader();
        for (Sale s : salesMap.values()) {
            if (s.getCustomerId() == customerId) {
                System.out.println(s);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No purchase history found for Customer ID " + customerId);
        }
    }

    public void viewSalesByPaymentMode(String mode) {
        boolean found = false;
        printSaleHeader();
        for (Sale s : salesMap.values()) {
            if (s.getPaymentMode().equalsIgnoreCase(mode)) {
                System.out.println(s);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No sales recorded for payment mode: " + mode);
        }
    }

    public void displaySalesAnalytics() {
        syncSales();
        if (salesMap.isEmpty()) {
            System.out.println("No sales data available for analytics.");
            return;
        }
        double totalRevenue = 0;
        Sale highestSale = null;

        for (Sale s : salesMap.values()) {
            totalRevenue += s.getTotalAmount();
            if (highestSale == null || s.getTotalAmount() > highestSale.getTotalAmount()) {
                highestSale = s;
            }
        }
        double avgSale = totalRevenue / salesMap.size();

        System.out.println("\n--- Sales Summary Analytics ---");
        System.out.println("Total Sales Transactions : " + salesMap.size());
        System.out.printf("Total Revenue Generated  : Rs.%.2f%n", totalRevenue);
        System.out.printf("Average Sale Value       : Rs.%.2f%n", avgSale);
        if (highestSale != null) {
            System.out.printf("Highest-Value Sale       : Sale #%d (Rs.%.2f by %s)%n",
                    highestSale.getSaleId(), highestSale.getTotalAmount(), highestSale.getCustomerName());
        }
    }

    public void displayRecentSales(int count) {
        syncSales();
        List<Sale> all = new ArrayList<>(salesMap.values());
        System.out.println("\n--- Recent Sales (LinkedHashMap Insertion Order) ---");
        printSaleHeader();
        int start = Math.max(0, all.size() - count);
        for (int i = all.size() - 1; i >= start; i--) {
            System.out.println(all.get(i));
        }
    }

    private void printSaleHeader() {
        System.out.printf("%-6s | %-6s | %-18s | %-12s | %-13s | %-8s%n",
                "SaleID", "CustID", "Customer Name", "Date", "Total Amount", "Mode");
        System.out.println("-------------------------------------------------------------------------------");
    }
}