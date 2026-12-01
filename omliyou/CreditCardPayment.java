package omliyou;

    // part B(1)

public class CreditCardPayment extends PaymentProcessor {
    
    private String cardNumber;
    private String cvv;

    public CreditCardPayment(String merchantId, String cardNumber, String cvv) {
        super(merchantId);
        this.cardNumber = cardNumber;
        this.cvv = cvv;
    }

    @Override
    public boolean processPayment(double amount) {
        System.out.println("[Credit Card] Обработка платежа на $" + amount + " (Merchant: " + getMerchantId() + ")");
        
        // валидация
        if (cardNumber != null && cardNumber.length() == 16 && cardNumber.matches("\\d+")) {
            System.out.println(" -> Успешно: Карта валидна.");
            return true;
        } else {
            System.out.println(" -> Ошибка: Неверный номер карты (ожидается 16 цифр).");
            return false;
        }
    }
}
