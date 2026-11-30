package model;

public class Admin extends User {
    public Admin(int userId, String userName) {
        super(userId, userName);
    }

    @Override
    public void displayRole() {
        System.out.println("Logged in as [ADMIN]: " + userName + " (ID: " + userId + ") - Full System & Inventory Access");
    }
}