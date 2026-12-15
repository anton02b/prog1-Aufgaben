package week5;

import java.util.Scanner;

public class MiniCalculator {

    public double add(double num1, double num2) {
        return num1 + num2;
    }

    public double div(double num1, double num2) {
        return num1 / num2;
    }

    // Extra
    public double sub(double num1, double num2) {
        return num1 - num2;
    }

    public double mul(double num1, double num2) {
        return num1 * num2;
    }

    // Benutzereingabe
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MiniCalculator calculator = new MiniCalculator();

        System.out.println("Eingabe Zahl 1: ");
        double num1 = scanner.nextDouble();

        System.out.println("Eingabe Zahl 2: ");
        double num2 = scanner.nextDouble();

        System.out.println("Eingabe Operator (+,-,*,/): ");
        String op = scanner.next();

        if (op.equals("+")) {
            double result = calculator.add(num1, num2);
            System.out.println("Ergebnis: " + result);
        } else if (op.equals("-")) {
            double result = calculator.sub(num1, num2);
            System.out.println("Ergebnis: " + result);
        } else if (op.equals("*")) {
            double result = calculator.mul(num1, num2);
            System.out.println("Ergebnis: " + result);
        } else if (op.equals("/")) {
            if (num2 == 0) {
                System.out.println("Fehler: Divisor kann nicht 0 sein");
            } else {
                double result = calculator.div(num1, num2);
                System.out.println("Ergebnis: " + result);
            }
        } else {
            System.out.println("Fehler: Operator muss +, -, *, / sein");
        }
        scanner.close();
    }
}