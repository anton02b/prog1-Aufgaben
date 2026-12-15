package week7.aufgabe1_3;

public class CreditCard extends PaymentMethod {
    public CreditCard(String holder) {
        super(holder);
    }

    @Override
    public void processPayment(double amount) {
        System.out.println(getHolder() + " paid " + amount + " EUR via credit card");
    }
}