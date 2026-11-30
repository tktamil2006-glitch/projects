package payment;

public class UpiPayment extends Payment {
    private String upiId;

    public UpiPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void processPayment(double amount) {
        System.out.printf("Processing UPI Payment of Rs.%.2f via [%s]... Transaction Approved!%n", amount, upiId);
    }

    @Override
    public String getPaymentMode() {
        return "UPI";
    }
}