// good/StripePaymentGateway.java
package latihan5_dip.good;

public class StripePaymentGateway implements PaymentGateway {
    @Override
    public String charge(String cardNumber, double amount) {
        String transactionId = "STRIPE-TXN-" + System.currentTimeMillis() % 100000;
        System.out.println("[StripePaymentGateway] Processing payment via Stripe");
        System.out.println("[StripePaymentGateway] Charging " + amount + " to card: " + cardNumber);
        System.out.println("[StripePaymentGateway] Payment successful - Transaction ID: " + transactionId);
        return transactionId;
    }
}