package interfaces;

public interface CustomerOperations {
    void addCustomer();
    void viewCustomers();
    void searchCustomerById(int customerId);
    void searchCustomerByPhone(String phone);
    void updateCustomer(int customerId);
    void deleteCustomer(int customerId);
}