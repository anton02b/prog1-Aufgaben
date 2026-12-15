package week7.aufgabe1_1;

public class CreditCard {
    private String cardHolder;

    public String getCardHolder() {
        return cardHolder;
    }

    public void setCardHolder(String cardHolder) {
        this.cardHolder = cardHolder;
    }

    public CreditCard(String cardHolder) {
        this.cardHolder = cardHolder;
    }

    public void payWithCreditCard(double amount) {
        System.out.println(cardHolder + " paid " + amount + " EUR via credit card.");
    }
}
