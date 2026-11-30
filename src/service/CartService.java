package service;

import model.CartItem;
import model.Customer;
import model.Product;
import model.ShoppingCart;

public class CartService {
    private final ProductService productService;
    private final CustomerService customerService;
    private final ShoppingCart cart = new ShoppingCart();
    private Customer activeCustomer;

    public CartService(ProductService productService, CustomerService customerService) {
        this.productService = productService;
        this.customerService = customerService;
    }

    public void selectCustomer(int customerId) {
        Customer c = customerService.getCustomer(customerId);
        if (c != null) {
            this.activeCustomer = c;
            System.out.println("Active Customer Selected: " + c.getCustomerName() + " (" + c.getPhone() + ")");
        } else {
            System.out.println("Customer ID " + customerId + " not found.");
        }
    }

    public Customer getActiveCustomer() {
        return activeCustomer;
    }

    public ShoppingCart getCart() {
        return cart;
    }

    public void addProductToCart(int productId, int quantity) {
        if (quantity <= 0) {
            System.out.println("Quantity must be at least 1.");
            return;
        }
        Product product = productService.getProductFromCache(productId);
        if (product == null) {
            System.out.println("Product ID " + productId + " not found.");
            return;
        }

        int alreadyInCart = 0;
        for (CartItem item : cart.getItems()) {
            if (item.getProduct().getProductId() == productId) {
                alreadyInCart = item.getQuantity();
                break;
            }
        }

        if (alreadyInCart + quantity > product.getStockQuantity()) {
            System.out.println("Insufficient stock! Available: " + product.getStockQuantity() + ", In Cart: " + alreadyInCart);
            return;
        }

        cart.addItem(new CartItem(product, quantity));
        System.out.println("Added " + quantity + " x " + product.getProductName() + " to cart.");
    }

    public void updateItemQuantity(int productId, int newQuantity) {
        Product product = productService.getProductFromCache(productId);
        if (product == null) {
            System.out.println("Product not found.");
            return;
        }
        if (newQuantity > product.getStockQuantity()) {
            System.out.println("Cannot set quantity above available stock (" + product.getStockQuantity() + ").");
            return;
        }
        if (cart.updateQuantity(productId, newQuantity)) {
            System.out.println(newQuantity <= 0 ? "Item removed from cart." : "Cart quantity updated.");
        } else {
            System.out.println("Product is not in the cart.");
        }
    }

    public void removeItem(int productId) {
        if (cart.removeItem(productId)) {
            System.out.println("Product removed from cart.");
        } else {
            System.out.println("Product not found in cart.");
        }
    }

    public void viewCart() {
        System.out.println("\n==================== CURRENT SHOPPING CART ====================");
        System.out.println("Customer: " + (activeCustomer != null ? activeCustomer.getCustomerName() + " (ID: " + activeCustomer.getCustomerId() + ")" : "Not Selected"));
        if (cart.isEmpty()) {
            System.out.println("Cart is currently empty.");
            return;
        }
        System.out.printf("%-6s | %-28s | %-10s | %-6s | %-12s%n",
                "ProdID", "Product Name", "Unit Price", "Qty", "Subtotal");
        System.out.println("-----------------------------------------------------------------------");
        for (CartItem item : cart.getItems()) {
            System.out.printf("%-6d | %-28s | Rs.%-7.2f | %-6d | Rs.%-9.2f%n",
                    item.getProduct().getProductId(),
                    item.getProduct().getProductName(),
                    item.getProduct().getPrice(),
                    item.getQuantity(),
                    item.getSubtotal());
        }
        System.out.println("-----------------------------------------------------------------------");
        System.out.printf("TOTAL CART AMOUNT: Rs.%.2f%n", cart.calculateTotal());
    }

    public void displayTotal() {
        System.out.printf("Final Cart Payable Amount: Rs.%.2f%n", cart.calculateTotal());
    }
}