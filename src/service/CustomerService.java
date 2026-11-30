package service;

import dao.CustomerDAO;
import interfaces.CustomerOperations;
import model.Customer;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class CustomerService implements CustomerOperations {
    private final CustomerDAO customerDAO = new CustomerDAO();
    private final Scanner scanner;
    private ArrayList<Customer> customerCache = new ArrayList<>();

    public CustomerService(Scanner scanner) {
        this.scanner = scanner;
        syncCustomers();
    }

    public final void syncCustomers() {
        try {
            customerCache = customerDAO.getAllCustomers();
        } catch (SQLException e) {
            System.out.println("Database Sync Error (Customers): " + e.getMessage());
        }
    }

    public Customer getCustomer(int customerId) {
        try {
            return customerDAO.getCustomerById(customerId);
        } catch (SQLException e) {
            System.out.println("Error fetching customer: " + e.getMessage());
            return null;
        }
    }

    @Override
    public void addCustomer() {
        try {
            System.out.print("Enter Customer Name: ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Customer name is required.");
                return;
            }
            System.out.print("Enter Phone Number: ");
            String phone = scanner.nextLine().trim();
            System.out.print("Enter Email: ");
            String email = scanner.nextLine().trim();
            System.out.print("Enter City: ");
            String city = scanner.nextLine().trim();

            Customer c = new Customer(name, phone, email, city);
            if (customerDAO.insertCustomer(c)) {
                syncCustomers();
                System.out.println("Customer registered successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Error registering customer (Phone/Email may already exist): " + e.getMessage());
        }
    }

    @Override
    public void viewCustomers() {
        syncCustomers();
        if (customerCache.isEmpty()) {
            System.out.println("No registered customers.");
            return;
        }
        printCustomerHeader();
        for (Customer c : customerCache) {
            System.out.println(c);
        }
        System.out.println("Total Registered Customers: " + customerCache.size());
    }

    @Override
    public void searchCustomerById(int customerId) {
        try {
            Customer c = customerDAO.getCustomerById(customerId);
            if (c != null) {
                printCustomerHeader();
                System.out.println(c);
            } else {
                System.out.println("Customer ID " + customerId + " not found.");
            }
        } catch (SQLException e) {
            System.out.println("Search error: " + e.getMessage());
        }
    }

    @Override
    public void searchCustomerByPhone(String phone) {
        try {
            Customer c = customerDAO.getCustomerByPhone(phone);
            if (c != null) {
                printCustomerHeader();
                System.out.println(c);
            } else {
                System.out.println("No customer found with phone: " + phone);
            }
        } catch (SQLException e) {
            System.out.println("Search error: " + e.getMessage());
        }
    }

    @Override
    public void updateCustomer(int customerId) {
        try {
            Customer existing = customerDAO.getCustomerById(customerId);
            if (existing == null) {
                System.out.println("Customer not found.");
                return;
            }
            System.out.print("Enter New Name (" + existing.getCustomerName() + "): ");
            String name = scanner.nextLine().trim();
            if (!name.isEmpty()) existing.setCustomerName(name);

            System.out.print("Enter New Phone (" + existing.getPhone() + "): ");
            String phone = scanner.nextLine().trim();
            if (!phone.isEmpty()) existing.setPhone(phone);

            System.out.print("Enter New Email (" + existing.getEmail() + "): ");
            String email = scanner.nextLine().trim();
            if (!email.isEmpty()) existing.setEmail(email);

            System.out.print("Enter New City (" + existing.getCity() + "): ");
            String city = scanner.nextLine().trim();
            if (!city.isEmpty()) existing.setCity(city);

            if (customerDAO.updateCustomer(existing)) {
                syncCustomers();
                System.out.println("Customer details updated successfully.");
            }
        } catch (SQLException e) {
            System.out.println("Error updating customer: " + e.getMessage());
        }
    }

    @Override
    public void deleteCustomer(int customerId) {
        try {
            if (customerDAO.hasSalesReferences(customerId)) {
                System.out.println("Cannot delete Customer ID " + customerId + ": existing sales records depend on this customer.");
                return;
            }
            if (customerDAO.deleteCustomer(customerId)) {
                syncCustomers();
                System.out.println("Customer deleted successfully.");
            } else {
                System.out.println("Customer ID not found.");
            }
        } catch (SQLException e) {
            System.out.println("Error deleting customer: " + e.getMessage());
        }
    }

    public void displayCustomersByCity(String city) {
        try {
            ArrayList<Customer> list = customerDAO.getCustomersByCity(city);
            if (list.isEmpty()) {
                System.out.println("No customers found in city: " + city);
                return;
            }
            printCustomerHeader();
            for (Customer c : list) {
                System.out.println(c);
            }
        } catch (SQLException e) {
            System.out.println("Error filtering by city: " + e.getMessage());
        }
    }

    private void printCustomerHeader() {
        System.out.printf("%-5s | %-20s | %-12s | %-25s | %-15s%n",
                "ID", "Customer Name", "Phone", "Email", "City");
        System.out.println("---------------------------------------------------------------------------------------");
    }
}