package week7.aufgabe1_1;

public class PayPal {
    private String accountHolder;

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public PayPal(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public void payWithPayPal(double amount) {
        System.out.println(accountHolder + " paid " + amount + " EUR via PayPal");
    }
}
