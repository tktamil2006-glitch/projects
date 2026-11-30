package service;

import dao.SalesDAO;
import model.Sale;

import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

public class ReportService {
    private final ProductService productService;
    private final CustomerService customerService;
    private final BillingService billingService;
    private final SalesDAO salesDAO = new SalesDAO();

    public ReportService(ProductService productService, CustomerService customerService, BillingService billingService) {
        this.productService = productService;
        this.customerService = customerService;
        this.billingService = billingService;
    }

    public void reportTotalInventory() {
        System.out.println("\n=== REPORT 1: TOTAL INVENTORY ===");
        productService.viewProducts();
    }

    public void reportLowStock() {
        System.out.println("\n=== REPORT 2: LOW STOCK ALERT ===");
        productService.viewLowStockProducts();
    }

    public void reportCategories() {
        System.out.println("\n=== REPORT 3: UNIQUE PRODUCT CATEGORIES ===");
        productService.displayUniqueCategories();
    }

    public void reportRevenue() {
        System.out.println("\n=== REPORT 4: REVENUE & SALES ANALYTICS ===");
        billingService.displaySalesAnalytics();
    }

    public void reportProductSalesAndBestSellers(boolean topOnly) {
        System.out.println(topOnly ? "\n=== REPORT 8: BEST-SELLING PRODUCTS ===" : "\n=== REPORT 5: PRODUCT-WISE SALES QUANTITY ===");
        try {
            Map<String, Integer> salesSummary = salesDAO.getProductSalesQuantities();
            System.out.printf("%-32s | %-15s%n", "Product Name", "Total Units Sold");
            System.out.println("----------------------------------------------------");
            int count = 0;
            for (Map.Entry<String, Integer> entry : salesSummary.entrySet()) {
                if (topOnly && (count >= 5 || entry.getValue() == 0)) break;
                System.out.printf("%-32s | %-15d%n", entry.getKey(), entry.getValue());
                count++;
            }
        } catch (SQLException e) {
            System.out.println("Error generating product sales report: " + e.getMessage());
        }
    }

    public void reportCustomerPurchaseHistory(int customerId) {
        System.out.println("\n=== REPORT 6: CUSTOMER PURCHASE HISTORY ===");
        billingService.viewCustomerSales(customerId);
    }

    public void reportPaymentModeTotals() {
        System.out.println("\n=== REPORT 7: PAYMENT MODE REVENUE BREAKDOWN ===");
        billingService.syncSales();
        LinkedHashMap<Integer, Sale> salesMap = billingService.getSalesMap();

        Map<String, Double> totals = new LinkedHashMap<>();
        totals.put("Cash", 0.0);
        totals.put("UPI", 0.0);
        totals.put("Card", 0.0);

        for (Sale s : salesMap.values()) {
            totals.put(s.getPaymentMode(), totals.getOrDefault(s.getPaymentMode(), 0.0) + s.getTotalAmount());
        }

        System.out.printf("%-15s | %-15s%n", "Payment Mode", "Total Revenue");
        System.out.println("-----------------------------------");
        for (Map.Entry<String, Double> entry : totals.entrySet()) {
            System.out.printf("%-15s | Rs.%-12.2f%n", entry.getKey(), entry.getValue());
        }
    }

    public void reportRecentTransactions() {
        System.out.println("\n=== REPORT 9: RECENT TRANSACTIONS ===");
        billingService.displayRecentSales(10);
    }

    public void reportStockHistory() {
        System.out.println("\n=== REPORT 10: STOCK MOVEMENT HISTORY ===");
        productService.viewStockHistory();
    }
}