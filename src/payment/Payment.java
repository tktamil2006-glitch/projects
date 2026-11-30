package payment;

public abstract class Payment {
    public abstract void processPayment(double amount);
    public abstract String getPaymentMode();
}