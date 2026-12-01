package omliyou;

    // part C

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<PaymentProcessor> paymentQueue = new ArrayList<>();
        
        paymentQueue.add(new CreditCardPayment("MERCH_01", "1234567812345678", "123")); 
        paymentQueue.add(new PayPalPayment("MERCH_02", "student@alatoo.edu.kg"));         
        paymentQueue.add(new CryptoPayment("MERCH_03", "0x71C7656EC7ab88b098defB751B7401B5f6d8976F")); 
        paymentQueue.add(new CreditCardPayment("MERCH_04", "12345", "999"));  // поидее ошибка

        System.out.println("=== ЗАПУСК ПАКЕТНОЙ ОБРАБОТКИ ПЛАТЕЖЕЙ ===\n");

        for (PaymentProcessor payment : paymentQueue) {
            boolean status = payment.processPayment(250.00);
            System.out.println("Статус операции: " + status + "\n");
        }

        // 4. Проверка безопасности абстракции (Test Abstraction Safety):
        // Попытка создать объект напрямую от абстрактного класса вызовет ошибку компиляции.
        
        // Раскомментируйте строку ниже для демонстрации ошибки:
        // PaymentProcessor p = new PaymentProcessor("M123");
        

    }
}
