package model;

public class StoreEmployee extends User {
    public StoreEmployee(int userId, String userName) {
        super(userId, userName);
    }

    @Override
    public void displayRole() {
        System.out.println("Logged in as [STORE EMPLOYEE]: " + userName + " (ID: " + userId + ") - Billing & Customer Operations Access");
    }
}