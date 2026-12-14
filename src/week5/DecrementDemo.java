package week5;

public class DecrementDemo {
    public static void main(String[] args){

        /* 10 bis 1 Schleifen
        System.out.println("for-Schleife:");
        for (int i1 = 10; i1 >= 0; i1--){
            System.out.println(i1);
        }

        int i2 = 10;

        System.out.println();
        System.out.println("while-Schleife:");
        while (i2 >= 0) {
            System.out.println(i2);
            i2--;
        */

        // 0 bis -5 Schleifen
        System.out.println("for-Schleife:");
        for (int i1 = 0; i1 >= -5; i1--){
            System.out.println(i1);
        }

        int i2 = 0;

        System.out.println();
        System.out.println("while-Schleife:");
        while (i2 >= -5) {
            System.out.println(i2);
            i2--;
        }

        /*
        3.3.1
        Bei i++ wird zuerst der alte Wert von i ausgegeben und danach 1 addiert.
        Bei i = i + 1 wird direkt der neue Wert von i ausgegeben.
        */

        int a = 5;
        int b = 5;

        System.out.println();
        System.out.println("Aufgabe 3.3.1");
        System.out.println(a++);
        System.out.println(a);
        System.out.println(b = b + 1);

        /*
        3.3.2
        Bei x++ wird zuerst der alte wert von x ausgegeben und danach 1 addiert.
        Bei ++x wird wie bei y = y + 1 direkt der neue Wert von y ausgegeben.
        */

        int x1 = 3;
        int x2 = 3;
        int y1 = x1++;
        int y2 = ++x2;

        System.out.println();
        System.out.println("Aufgabe 3.3.2");
        System.out.println(y1);
        System.out.println(y2);
    }
}