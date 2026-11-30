import model.Admin;
import model.StoreEmployee;
import model.User;
import payment.CardPayment;
import payment.CashPayment;
import payment.Payment;
import payment.UpiPayment;
import service.*;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("================================================");
        System.out.println("      SMART RETAIL STORE MANAGEMENT SYSTEM      ");
        System.out.println("================================================");

        // Inheritance & Role Demonstration
        System.out.print("Select Operator Role (1. Admin | 2. Store Employee): ");
        int roleChoice = readInt();
        User currentUser = (roleChoice == 1)
                ? new Admin(101, "Store Manager")
                : new StoreEmployee(201, "Cashier Counter 1");
        currentUser.displayRole();

        // Initialize Services (Loads MySQL data into Java Collections)
        ProductService productService = new ProductService(scanner);
        CustomerService customerService = new CustomerService(scanner);
        CartService cartService = new CartService(productService, customerService);
        BillingService billingService = new BillingService(productService);
        ReportService reportService = new ReportService(productService, customerService, billingService);

        boolean running = true;
        while (running) {
            System.out.println("\n================================================");
            System.out.println("      SMART RETAIL STORE MANAGEMENT SYSTEM      ");
            System.out.println("================================================");
            System.out.println("1. Product Management");
            System.out.println("2. Customer Management");
            System.out.println("3. Shopping Cart");
            System.out.println("4. Generate Bill");
            System.out.println("5. Inventory Management");
            System.out.println("6. Sales History");
            System.out.println("7. Business Reports");
            System.out.println("8. Exit");
            System.out.print("\nEnter Your Choice: ");

            int choice = readInt();
            switch (choice) {
                case 1 -> productMenu(productService, currentUser);
                case 2 -> customerMenu(customerService);
                case 3 -> shoppingCartMenu(cartService, productService, billingService);
                case 4 -> executeCheckoutFlow(cartService, billingService);
                case 5 -> inventoryMenu(productService);
                case 6 -> salesHistoryMenu(billingService);
                case 7 -> reportsMenu(reportService);
                case 8 -> {
                    System.out.println("Exiting Smart Retail Store Management System. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please enter 1-8.");
            }
        }
    }

    private static void productMenu(ProductService productService, User currentUser) {
        while (true) {
            System.out.println("\n========== PRODUCT MANAGEMENT ==========");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Display Products by Category");
            System.out.println("7. Display Low Stock Products");
            System.out.println("8. View Sorted Prices & Categories (Collections)");
            System.out.println("9. View Recently Viewed Products");
            System.out.println("10. Back to Main Menu");
            System.out.print("Enter Choice: ");

            int ch = readInt();
            switch (ch) {
                case 1 -> {
                    if (!(currentUser instanceof Admin)) {
                        System.out.println("Access Note: Admin privileges recommended, proceeding with product entry.");
                    }
                    productService.addProduct();
                }
                case 2 -> productService.viewProducts();
                case 3 -> {
                    System.out.print("Enter Product ID to search: ");
                    productService.searchProduct(readInt());
                }
                case 4 -> {
                    System.out.print("Enter Product ID to update: ");
                    productService.updateProduct(readInt());
                }
                case 5 -> {
                    System.out.print("Enter Product ID to delete: ");
                    productService.deleteProduct(readInt());
                }
                case 6 -> {
                    System.out.print("Enter Category Name: ");
                    productService.searchProductsByCategory(scanner.nextLine().trim());
                }
                case 7 -> productService.viewLowStockProducts();
                case 8 -> {
                    productService.displayUniqueCategories();
                    productService.displayProductsSortedByPrice();
                }
                case 9 -> productService.viewRecentlyViewedProducts();
                case 10 -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void customerMenu(CustomerService customerService) {
        while (true) {
            System.out.println("\n========== CUSTOMER MANAGEMENT ==========");
            System.out.println("1. Register New Customer");
            System.out.println("2. View All Customers");
            System.out.println("3. Search Customer by ID");
            System.out.println("4. Search Customer by Phone");
            System.out.println("5. Update Customer Details");
            System.out.println("6. Delete Customer");
            System.out.println("7. Display Customers by City");
            System.out.println("8. Back to Main Menu");
            System.out.print("Enter Choice: ");

            int ch = readInt();
            switch (ch) {
                case 1 -> customerService.addCustomer();
                case 2 -> customerService.viewCustomers();
                case 3 -> {
                    System.out.print("Enter Customer ID: ");
                    customerService.searchCustomerById(readInt());
                }
                case 4 -> {
                    System.out.print("Enter Phone Number: ");
                    customerService.searchCustomerByPhone(scanner.nextLine().trim());
                }
                case 5 -> {
                    System.out.print("Enter Customer ID to update: ");
                    customerService.updateCustomer(readInt());
                }
                case 6 -> {
                    System.out.print("Enter Customer ID to delete: ");
                    customerService.deleteCustomer(readInt());
                }
                case 7 -> {
                    System.out.print("Enter City Name: ");
                    customerService.displayCustomersByCity(scanner.nextLine().trim());
                }
                case 8 -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void shoppingCartMenu(CartService cartService, ProductService productService, BillingService billingService) {
        while (true) {
            System.out.println("\n========== SHOPPING CART ==========");
            System.out.println("1. Select Customer");
            System.out.println("2. View Products");
            System.out.println("3. Add Product to Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Update Cart Quantity");
            System.out.println("6. Remove Cart Item");
            System.out.println("7. Calculate Total");
            System.out.println("8. Checkout");
            System.out.println("9. Back to Main Menu");
            System.out.print("Enter Choice: ");

            int ch = readInt();
            switch (ch) {
                case 1 -> {
                    System.out.print("Enter Customer ID: ");
                    cartService.selectCustomer(readInt());
                }
                case 2 -> productService.viewProducts();
                case 3 -> {
                    System.out.print("Enter Product ID: ");
                    int pid = readInt();
                    System.out.print("Enter Quantity: ");
                    int qty = readInt();
                    cartService.addProductToCart(pid, qty);
                }
                case 4 -> cartService.viewCart();
                case 5 -> {
                    System.out.print("Enter Product ID in cart: ");
                    int pid = readInt();
                    System.out.print("Enter New Quantity (0 to remove): ");
                    int qty = readInt();
                    cartService.updateItemQuantity(pid, qty);
                }
                case 6 -> {
                    System.out.print("Enter Product ID to remove: ");
                    cartService.removeItem(readInt());
                }
                case 7 -> cartService.displayTotal();
                case 8 -> executeCheckoutFlow(cartService, billingService);
                case 9 -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void executeCheckoutFlow(CartService cartService, BillingService billingService) {
        cartService.viewCart();
        if (cartService.getActiveCustomer() == null || cartService.getCart().isEmpty()) {
            System.out.println("Ensure both an active customer is selected and the cart has items before billing.");
            return;
        }

        System.out.println("\nSelect Payment Method:");
        System.out.println("1. Cash");
        System.out.println("2. UPI");
        System.out.println("3. Card");
        System.out.print("Enter Choice: ");
        int payChoice = readInt();

        Payment payment;
        switch (payChoice) {
            case 1 -> payment = new CashPayment();
            case 2 -> {
                System.out.print("Enter Customer UPI ID (e.g., user@upi): ");
                payment = new UpiPayment(scanner.nextLine().trim());
            }
            case 3 -> {
                System.out.print("Enter Last 4 Digits of Card: ");
                payment = new CardPayment(scanner.nextLine().trim());
            }
            default -> {
                System.out.println("Invalid payment mode selected.");
                return;
            }
        }

        billingService.processCheckout(cartService.getActiveCustomer(), cartService.getCart(), payment);
    }

    private static void inventoryMenu(ProductService productService) {
        while (true) {
            System.out.println("\n========== INVENTORY MANAGEMENT ==========");
            System.out.println("1. View All Inventory");
            System.out.println("2. Add New Stock (STOCK_IN)");
            System.out.println("3. View Low-Stock Products (< 10)");
            System.out.println("4. Search Inventory by Category");
            System.out.println("5. View Stock Quantities (TreeMap)");
            System.out.println("6. View Stock Change History");
            System.out.println("7. Back to Main Menu");
            System.out.print("Enter Choice: ");

            int ch = readInt();
            switch (ch) {
                case 1 -> productService.viewInventory();
                case 2 -> {
                    System.out.print("Enter Product ID: ");
                    int pid = readInt();
                    System.out.print("Enter Quantity to Add: ");
                    int qty = readInt();
                    productService.addStock(pid, qty);
                }
                case 3 -> productService.viewLowStockProducts();
                case 4 -> {
                    System.out.print("Enter Category: ");
                    productService.searchProductsByCategory(scanner.nextLine().trim());
                }
                case 5 -> productService.viewStockTreeMap();
                case 6 -> productService.viewStockHistory();
                case 7 -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void salesHistoryMenu(BillingService billingService) {
        while (true) {
            System.out.println("\n========== SALES HISTORY ==========");
            System.out.println("1. Display All Sales");
            System.out.println("2. Search Sale by Sale ID (Includes Line Items)");
            System.out.println("3. Display Customer Purchase History");
            System.out.println("4. Display Sales by Payment Mode");
            System.out.println("5. Sales Analytics (Total, Avg, Highest, Count)");
            System.out.println("6. Display Recent Sales (LinkedHashMap)");
            System.out.println("7. Back to Main Menu");
            System.out.print("Enter Choice: ");

            int ch = readInt();
            switch (ch) {
                case 1 -> billingService.viewAllSales();
                case 2 -> {
                    System.out.print("Enter Sale ID: ");
                    billingService.searchSaleById(readInt());
                }
                case 3 -> {
                    System.out.print("Enter Customer ID: ");
                    billingService.viewCustomerSales(readInt());
                }
                case 4 -> {
                    System.out.print("Enter Payment Mode (Cash/UPI/Card): ");
                    billingService.viewSalesByPaymentMode(scanner.nextLine().trim());
                }
                case 5 -> billingService.displaySalesAnalytics();
                case 6 -> billingService.displayRecentSales(10);
                case 7 -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void reportsMenu(ReportService reportService) {
        while (true) {
            System.out.println("\n========== BUSINESS REPORTS ==========");
            System.out.println("1. Total Inventory Report");
            System.out.println("2. Low Stock Report");
            System.out.println("3. Category Report");
            System.out.println("4. Revenue Report");
            System.out.println("5. Product-Wise Sales Report");
            System.out.println("6. Customer Purchase Report");
            System.out.println("7. Payment Mode Report (Cash, UPI, Card)");
            System.out.println("8. Best-Selling Products Report");
            System.out.println("9. Recent Transactions Report");
            System.out.println("10. Stock Movement History Report");
            System.out.println("11. Back to Main Menu");
            System.out.print("Enter Choice: ");

            int ch = readInt();
            switch (ch) {
                case 1 -> reportService.reportTotalInventory();
                case 2 -> reportService.reportLowStock();
                case 3 -> reportService.reportCategories();
                case 4 -> reportService.reportRevenue();
                case 5 -> reportService.reportProductSalesAndBestSellers(false);
                case 6 -> {
                    System.out.print("Enter Customer ID: ");
                    reportService.reportCustomerPurchaseHistory(readInt());
                }
                case 7 -> reportService.reportPaymentModeTotals();
                case 8 -> reportService.reportProductSalesAndBestSellers(true);
                case 9 -> reportService.reportRecentTransactions();
                case 10 -> reportService.reportStockHistory();
                case 11 -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Please enter an integer: ");
            }
        }
    }
}