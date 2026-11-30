package interfaces;

public interface InventoryOperations {
    void viewInventory();
    void addStock(int productId, int quantity);
    void viewLowStockProducts();
    void viewStockHistory();
}