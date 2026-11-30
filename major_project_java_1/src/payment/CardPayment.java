

package payment;

public class CardPayment extends Payment {
    private String cardLastFour;

    public CardPayment(String cardLastFour) {
        this.cardLastFour = cardLastFour;
    }

    @Override
    public void processPayment(double amount) {
        System.out.printf("Processing Card Payment of Rs.%.2f on Card ending ****%s... Authorization Successful!%n", amount, cardLastFour);
    }

    @Override
    public String getPaymentMode() {
        return "Card";
    }
}