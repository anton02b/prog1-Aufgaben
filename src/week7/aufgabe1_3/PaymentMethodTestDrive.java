package week7.aufgabe1_3;

import java.util.ArrayList;

public class PaymentMethodTestDrive {
    public static void main(String[] args){

        ArrayList<PaymentMethod> paymentMethods = new ArrayList<>();

        paymentMethods.add(new CreditCard("Jana"));
        paymentMethods.add(new PayPal("Florian"));
        paymentMethods.add(new GooglePay("Alice"));

        for (PaymentMethod method : paymentMethods) {
            System.out.println("Holder: " + method.getHolder());
            method.processPayment(100.0);
            System.out.println();

            System.out.println("Holder: " + method.getHolder());
            method.refundPayment(50.0);
            System.out.println();

        }
    }
}