package week7.aufgabe1_2;

public class CreditCard extends PaymentMethod {
    public CreditCard(String holder) {
        super(holder);
    }

    public void payWithCreditCard(double amount) {
        System.out.println(getHolder() + " paid " + amount + " EUR via credit card.");
    }
}