package payment;

public class CashPayment extends Payment {
    @Override
    public void processPayment(double amount) {
        System.out.printf("Processing Cash Payment of Rs.%.2f... Cash received and verified.%n", amount);
    }

    @Override
    public String getPaymentMode() {
        return "Cash";
    }
}