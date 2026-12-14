package week5;

public class BreakDemo {
    public static void main(String[] args) {

        int[] numbers1;
        int[] numbers2;
        int[] numbers3;
        int[] numbers4;
        boolean found = false;

        numbers1 = new int[]{10,20,30,40,50,60,70};
        numbers2 = new int[]{5,15,25,35,45};
        numbers3 = new int[]{60,70,80,90};
        numbers4 = new int[0];

        System.out.println("numbers1    : [10, 20, 30, 40, 50, 60, 70]");
        System.out.println("Kriterium   : 50");
        System.out.println();
        if (numbers1.length == 0) {
            System.out.println("Array ist leer. Kein Wert ueberpruefbar.");
        }
        else {
        System.out.println("Ueberpruefte Werte:");
        for (int number1 : numbers1) {
            System.out.println(number1);
            if (number1 > 50) {
                System.out.println("Gefundener Wert: " + number1);
                found = true;
                break;
            }
        }
        if (found == false) {
            System.out.println("Kein Wert erfüllt die Bedingung.");
        }
        }

        System.out.println();
        System.out.println();

        System.out.println("numbers2    : [5, 15, 25, 35, 45]");
        System.out.println("Kriterium   : 50");
        System.out.println();
        if (numbers2.length == 0) {
            System.out.println("Array ist leer. Kein Wert ueberpruefbar.");
        }
        else {
            System.out.println("Ueberpruefte Werte:");
            for (int number2 : numbers2) {
                System.out.println(number2);
                found = false;
                if (number2 > 50) {
                    System.out.println("Gefundener Wert: " + number2);
                    found = true;
                    break;
                }
            }
            if (found == false) {
                System.out.println("Kein Wert erfüllt die Bedingung.");
            }
        }

        System.out.println();
        System.out.println();

        System.out.println("numbers3    : [60, 70, 80, 90]");
        System.out.println("Kriterium   : 50");
        System.out.println();
        if (numbers3.length == 0) {
            System.out.println("Array ist leer. Kein Wert ueberpruefbar.");
        }
        else {
            System.out.println("Ueberpruefte Werte:");
            for (int number3 : numbers3) {
                System.out.println(number3);
                found = false;
                if (number3 > 50) {
                    System.out.println("Gefundener Wert: " + number3);
                    found = true;
                    break;
                }
            }
            if (found == false) {
                System.out.println("Kein Wert erfüllt die Bedingung.");
            }
        }

        System.out.println();
        System.out.println();

        System.out.println("numbers4    : []");
        System.out.println("Kriterium   : 50");
        System.out.println();
        if (numbers4.length == 0) {
            System.out.println("Array ist leer. Kein Wert ueberpruefbar.");
        }
        else {
            System.out.println("Ueberpruefte Werte:");
            for (int number4 : numbers4) {
                System.out.println(number4);
                found = false;
                if (number4 > 50) {
                    System.out.println("Gefundener Wert: " + number4);
                    found = true;
                    break;
                }
            }
            if (found == false) {
                System.out.println("Kein Wert erfüllt die Bedingung.");
            }
        }
    }
}