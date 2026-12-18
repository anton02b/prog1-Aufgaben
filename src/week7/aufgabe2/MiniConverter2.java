package week7.aufgabe2;

import java.util.Scanner;

public class MiniConverter2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Eingabe Einheit (C, F, km, mi):");
        String unit = scanner.next();

        System.out.println("Eingabe Wert:");
        double val = scanner.nextDouble();

        ConversionStrategy strategy = null;
        String targetUnit = "";

        if (unit.equals("C")) {
            strategy = new CelsiusToFahrenheit();
            targetUnit = "F";
        } else if (unit.equals("F")) {
            strategy = new FahrenheitToCelsius();
            targetUnit = "C";
        } else if (unit.equals("km")) {
            strategy = new KilometerToMiles();
            targetUnit = "mi";
        } else if (unit.equals("mi")) {
            strategy = new MilesToKilometer();
            targetUnit = "km";
        }
        if (strategy != null) {
            double result = strategy.convert(val);
            System.out.println(val + " " + unit + " = " + result + " " + targetUnit);
        }
        else {
            System.out.println("Fehler: Einheit muss C, F, km, mi sein");
        }
        scanner.close();
    }
}