package service;

import dao.InventoryDAO;
import dao.ProductDAO;
import interfaces.InventoryOperations;
import interfaces.ProductOperations;
import model.Product;
import model.StockHistory;

import java.sql.SQLException;
import java.util.*;

public class ProductService implements ProductOperations, InventoryOperations {
    private final ProductDAO productDAO = new ProductDAO();
    private final InventoryDAO inventoryDAO = new InventoryDAO();
    private final Scanner scanner;

    // Required Collections
    private ArrayList<Product> productList = new ArrayList<>();
    private HashMap<Integer, Product> productMap = new HashMap<>();
    private HashSet<String> categorySet = new HashSet<>();
    private TreeSet<Double> priceSet = new TreeSet<>();
    private LinkedHashSet<Integer> recentlyViewedIds = new LinkedHashSet<>();
    private TreeMap<Integer, Integer> stockMap = new TreeMap<>();

    public ProductService(Scanner scanner) {
        this.scanner = scanner;
        syncCollections();
    }

    public final void syncCollections() {
        try {
            productList = productDAO.getAllProducts();
            productMap.clear();
            categorySet.clear();
            priceSet.clear();
            stockMap.clear();

            for (Product p : productList) {
                productMap.put(p.getProductId(), p);
                categorySet.add(p.getCategory());
                priceSet.add(p.getPrice());
                stockMap.put(p.getProductId(), p.getStockQuantity());
            }
        } catch (SQLException e) {
            System.out.println("Database Sync Error (Products): " + e.getMessage());
        }
    }

    public Product getProductFromCache(int productId) {
        return productMap.get(productId);
    }

    public ArrayList<Product> getProductList() {
        return productList;
    }

    public HashSet<String> getCategorySet() {
        return categorySet;
    }

    @Override
    public void addProduct() {
        try {
            System.out.print("Enter Product Name: ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Product name cannot be empty.");
                return;
            }
            System.out.print("Enter Category: ");
            String category = scanner.nextLine().trim();
            System.out.print("Enter Price: ");
            double price = Double.parseDouble(scanner.nextLine().trim());
            if (price <= 0) {
                System.out.println("Price must be greater than 0.");
                return;
            }
            System.out.print("Enter Initial Stock Quantity: ");
            int stock = Integer.parseInt(scanner.nextLine().trim());
            if (stock < 0) {
                System.out.println("Stock cannot be negative.");
                return;
            }
            System.out.print("Enter Supplier Name: ");
            String supplier = scanner.nextLine().trim();

            Product p = new Product(name, category, price, stock, supplier);
            if (productDAO.insertProduct(p)) {
                syncCollections();
                System.out.println("Product added successfully and collections synchronized!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric input.");
        } catch (SQLException e) {
            System.out.println("Error adding product: " + e.getMessage());
        }
    }

    @Override
    public void viewProducts() {
        syncCollections();
        if (productList.isEmpty()) {
            System.out.println("No products available.");
            return;
        }
        printProductHeader();
        for (Product p : productList) {
            System.out.println(p);
        }
    }

    @Override
    public void searchProduct(int productId) {
        Product p = productMap.get(productId); // Fast O(1) lookup via HashMap
        if (p != null) {
            recentlyViewedIds.remove(productId);
            recentlyViewedIds.add(productId); // Track order via LinkedHashSet
            printProductHeader();
            System.out.println(p);
        } else {
            System.out.println("Product ID " + productId + " not found.");
        }
    }

    public void viewRecentlyViewedProducts() {
        if (recentlyViewedIds.isEmpty()) {
            System.out.println("No recently viewed products in this session.");
            return;
        }
        System.out.println("\n--- Recently Viewed Products (LinkedHashSet Order) ---");
        printProductHeader();
        for (Integer id : recentlyViewedIds) {
            Product p = productMap.get(id);
            if (p != null) System.out.println(p);
        }
    }

    public void searchProductsByCategory(String category) {
        boolean found = false;
        printProductHeader();
        for (Product p : productList) {
            if (p.getCategory().equalsIgnoreCase(category)) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No products found in category: " + category);
        }
    }

    public void displayProductsSortedByPrice() {
        ArrayList<Product> sorted = new ArrayList<>(productList);
        sorted.sort(Comparator.comparingDouble(Product::getPrice));
        System.out.println("\n--- Products Sorted by Price (Ascending) ---");
        printProductHeader();
        for (Product p : sorted) {
            System.out.println(p);
        }
        System.out.println("Unique Sorted Price Points (TreeSet): " + priceSet);
    }

    public void displayUniqueCategories() {
        System.out.println("\n--- Unique Product Categories (HashSet) ---");
        for (String cat : categorySet) {
            System.out.println("- " + cat);
        }
    }

    @Override
    public void updateProduct(int productId) {
        Product p = productMap.get(productId);
        if (p == null) {
            System.out.println("Product not found.");
            return;
        }
        System.out.println("1. Update Price\n2. Update Stock Quantity");
        System.out.print("Select option: ");
        try {
            int opt = Integer.parseInt(scanner.nextLine().trim());
            if (opt == 1) {
                System.out.print("Enter new price: ");
                double newPrice = Double.parseDouble(scanner.nextLine().trim());
                if (newPrice <= 0) {
                    System.out.println("Price must be positive.");
                    return;
                }
                if (productDAO.updateProductPrice(productId, newPrice)) {
                    syncCollections();
                    System.out.println("Price updated successfully.");
                }
            } else if (opt == 2) {
                System.out.print("Enter new stock quantity: ");
                int newStock = Integer.parseInt(scanner.nextLine().trim());
                if (newStock < 0) {
                    System.out.println("Stock cannot be negative.");
                    return;
                }
                if (productDAO.updateProductStock(productId, newStock)) {
                    syncCollections();
                    System.out.println("Stock updated successfully.");
                }
            } else {
                System.out.println("Invalid option.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric input.");
        } catch (SQLException e) {
            System.out.println("Database update failed: " + e.getMessage());
        }
    }

    @Override
    public void deleteProduct(int productId) {
        if (!productMap.containsKey(productId)) {
            System.out.println("Product ID not found.");
            return;
        }
        try {
            if (productDAO.hasSalesReferences(productId)) {
                System.out.println("Cannot delete Product ID " + productId + ": referenced in existing sales records.");
                return;
            }
            if (productDAO.deleteProduct(productId)) {
                recentlyViewedIds.remove(productId);
                syncCollections();
                System.out.println("Product deleted successfully.");
            }
        } catch (SQLException e) {
            System.out.println("Error deleting product: " + e.getMessage());
        }
    }

    @Override
    public void viewInventory() {
        viewProducts();
    }

    @Override
    public void addStock(int productId, int quantity) {
        if (quantity <= 0) {
            System.out.println("Quantity to add must be greater than 0.");
            return;
        }
        try {
            if (inventoryDAO.addStockTransaction(productId, quantity)) {
                syncCollections();
                System.out.println("Stock added and logged in stock_history!");
            }
        } catch (SQLException e) {
            System.out.println("Failed to add stock: " + e.getMessage());
        }
    }

    @Override
    public void viewLowStockProducts() {
        System.out.println("\n--- Low Stock Alert (Stock < 10) ---");
        printProductHeader();
        boolean any = false;
        for (Product p : productList) {
            if (p.getStockQuantity() < 10) {
                System.out.println(p);
                any = true;
            }
        }
        if (!any) {
            System.out.println("All products have sufficient stock (>= 10).");
        }
    }

    public void viewStockTreeMap() {
        System.out.println("\n--- Stock Quantities by Product ID (TreeMap Sorted) ---");
        System.out.printf("%-12s | %-30s | %-10s%n", "Product ID", "Product Name", "Stock Qty");
        System.out.println("------------------------------------------------------------");
        for (Map.Entry<Integer, Integer> entry : stockMap.entrySet()) {
            Product p = productMap.get(entry.getKey());
            String name = (p != null) ? p.getProductName() : "Unknown";
            System.out.printf("%-12d | %-30s | %-10d%n", entry.getKey(), name, entry.getValue());
        }
    }

    @Override
    public void viewStockHistory() {
        try {
            List<StockHistory> list = inventoryDAO.getAllStockHistory();
            System.out.println("\n--- Stock Movement History ---");
            System.out.printf("%-6s | %-6s | %-28s | %-10s | %-6s | %-12s%n",
                    "HistID", "ProdID", "Product Name", "Type", "Qty", "Date");
            System.out.println("--------------------------------------------------------------------------------");
            for (StockHistory sh : list) {
                System.out.println(sh);
            }
        } catch (SQLException e) {
            System.out.println("Error loading stock history: " + e.getMessage());
        }
    }

    private void printProductHeader() {
        System.out.printf("%-5s | %-30s | %-13s | %-12s | %-6s | %-22s%n",
                "ID", "Product Name", "Category", "Price", "Stock", "Supplier");
        System.out.println("----------------------------------------------------------------------------------------------------");
    }
}