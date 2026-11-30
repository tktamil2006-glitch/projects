package model;

import java.util.LinkedList;
import java.util.List;

public class ShoppingCart {
    private LinkedList<CartItem> items = new LinkedList<>();

    public void addItem(CartItem newItem) {
        for (CartItem item : items) {
            if (item.getProduct().getProductId() == newItem.getProduct().getProductId()) {
                item.setQuantity(item.getQuantity() + newItem.getQuantity());
                return;
            }
        }
        items.add(newItem);
    }

    public boolean updateQuantity(int productId, int newQuantity) {
        for (CartItem item : items) {
            if (item.getProduct().getProductId() == productId) {
                if (newQuantity <= 0) {
                    items.remove(item);
                } else {
                    item.setQuantity(newQuantity);
                }
                return true;
            }
        }
        return false;
    }

    public boolean removeItem(int productId) {
        return items.removeIf(item -> item.getProduct().getProductId() == productId);
    }

    public List<CartItem> getItems() {
        return items;
    }

    public double calculateTotal() {
        double total = 0.0;
        for (CartItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void clear() {
        items.clear();
    }
}