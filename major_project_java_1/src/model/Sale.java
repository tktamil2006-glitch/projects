package model;

import java.sql.Date;

public class Sale {
    private int saleId;
    private int customerId;
    private String customerName;
    private Date saleDate;
    private double totalAmount;
    private String paymentMode;

    public Sale(int saleId, int customerId, String customerName, Date saleDate, double totalAmount, String paymentMode) {
        this.saleId = saleId;
        this.customerId = customerId;
        this.customerName = customerName;
        this.saleDate = saleDate;
        this.totalAmount = totalAmount;
        this.paymentMode = paymentMode;
    }

    public Sale(int customerId, Date saleDate, double totalAmount, String paymentMode) {
        this(0, customerId, "", saleDate, totalAmount, paymentMode);
    }

    public int getSaleId() { return saleId; }
    public void setSaleId(int saleId) { this.saleId = saleId; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public Date getSaleDate() { return saleDate; }
    public void setSaleDate(Date saleDate) { this.saleDate = saleDate; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public String getPaymentMode() { return paymentMode; }
    public void setPaymentMode(String paymentMode) { this.paymentMode = paymentMode; }

    @Override
    public String toString() {
        return String.format("%-6d | %-6d | %-18s | %-12s | Rs.%-10.2f | %-8s",
                saleId, customerId, customerName, saleDate, totalAmount, paymentMode);
    }
}