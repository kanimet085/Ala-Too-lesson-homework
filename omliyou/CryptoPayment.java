package omliyou;

    // part B(3)

public class CryptoPayment extends PaymentProcessor {
    
    private String walletAddress;

    public CryptoPayment(String merchantId, String walletAddress) {
        super(merchantId); 
        this.walletAddress = walletAddress;
    }

    @Override
    public boolean processPayment(double amount) {
        System.out.println("[Crypto] Обработка платежа на $" + amount + " (Merchant: " + getMerchantId() + ")");
        
        if (walletAddress != null && walletAddress.startsWith("0x")) {
            System.out.println(" -> Успешно: Транзакция отправлена на кошелек " + walletAddress);
            return true;
        } else {
            System.out.println(" -> Ошибка: Адрес кошелька должен начинаться с '0x'.");
            return false;
        }
    }
}
