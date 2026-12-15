package week7.aufgabe1_3;

public class GooglePay extends PaymentMethod {
    public GooglePay(String holder){
        super(holder);
    }

    @Override
    public void processPayment(double amount) {
        System.out.println(getHolder() + " paid " + amount + " EUR via GooglePay");
    }

    @Override
    public void refundPayment(double amount) {
        System.out.println(getHolder() + " received a refund of " + amount + " EUR via GooglePay");
    }
}