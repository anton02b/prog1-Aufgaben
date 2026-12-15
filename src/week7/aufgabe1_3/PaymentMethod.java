package week7.aufgabe1_3;

public class PaymentMethod {
    private String holder;

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public PaymentMethod(String holder) {
        this.holder = holder;
    }

    public void processPayment(double amount){
        System.out.println(getHolder() + " paid " + amount + " EUR");
    }

    public void refundPayment(double amount){
        System.out.println(getHolder() + " received a refund of " + amount + " EUR");
    }
}