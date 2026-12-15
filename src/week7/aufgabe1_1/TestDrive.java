package week7.aufgabe1_1;

public class TestDrive {
    public static void main(String[] args) {

        CreditCard creditCard = new CreditCard("Jana");
        PayPal payPal = new PayPal("Florian");

        creditCard.payWithCreditCard(100.0);
        System.out.println();
        payPal.payWithPayPal(100.0);

    }
}
