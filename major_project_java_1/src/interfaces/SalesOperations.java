package interfaces;

import model.Customer;
import model.ShoppingCart;
import payment.Payment;

public interface SalesOperations {
    boolean processCheckout(Customer customer, ShoppingCart cart, Payment payment);
    void viewAllSales();
    void searchSaleById(int saleId);
    void viewCustomerSales(int customerId);
}