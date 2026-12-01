package omliyou;

    // part B(2)

public class PayPalPayment extends PaymentProcessor {

    private String emailAddress;

    public PayPalPayment(String merchantId, String emailAddress) {
        super(merchantId); 
        this.emailAddress = emailAddress;
    }

    @Override
    public boolean processPayment(double amount) {
        System.out.println("[PayPal] Обработка платежа на $" + amount + " (Merchant: " + getMerchantId() + ")");
        
        // валидация 
        if (emailAddress != null && emailAddress.contains("@") && emailAddress.contains(".")) {
            System.out.println(" -> Успешно: Аккаунт " + emailAddress + " подтвержден.");
            return true;
        } else {
            System.out.println(" -> Ошибка: Некорректный email адрес.");
            return false;
        }
    }
}
