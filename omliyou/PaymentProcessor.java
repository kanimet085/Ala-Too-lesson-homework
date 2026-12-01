package omliyou;

    // part A(1)

public abstract class PaymentProcessor {
    
    private String merchantId;

    public PaymentProcessor(String merchantId) {
        this.merchantId = merchantId;
    }

    public abstract boolean processPayment(double amount);

    public String getMerchantId() {
        return this.merchantId;
    }
}
