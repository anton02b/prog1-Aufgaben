package week7.aufgabe1_2;

public class PaymentMethodTestDrive {
    public static void main(String[] args){

        CreditCard creditCard = new CreditCard("Jana");
        PayPal payPal = new PayPal("Florian");
        GooglePay googlePay = new GooglePay("Alice");

        System.out.println("Holder: " + creditCard.getHolder());
        creditCard.payWithCreditCard(100.0);
        System.out.println();

        System.out.println("Holder: " + payPal.getHolder());
        payPal.payWithPayPal(100.0);
        System.out.println();

        System.out.println("Holder: " + googlePay.getHolder());
        googlePay.payWithGooglePay(100.0);

    }
}