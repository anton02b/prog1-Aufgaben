package week7.aufgabe1_2;

//  1.2.2
//  Jede CreditCard ist eine PaymentMethod, und jede VirtualCreditCard ist eine CreditCard
//  und somit auch eine PaymentMethod.

//  1.2.4
//  Wenn CreditCard direkt auf holder zugreifen will, schlägt die Kompilierung fehl,
//  da holder private ist. getHolder() ist public.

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
}