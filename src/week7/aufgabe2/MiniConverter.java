package week7.aufgabe2;

import java.util.Scanner;

public class MiniConverter {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        MiniConverter converter = new MiniConverter();

        System.out.println("Eingabe Einheit (C, F, km, mi):");
        String unit = scanner.next();

        System.out.println("Eingabe Wert:");
        double val = scanner.nextDouble();

        if(unit.equals("C")) {
            CelsiusToFahrenheit celsius = new CelsiusToFahrenheit();
            double result = celsius.convert(val);
            System.out.println(val + " C = " + result + " F");
        }
        else if(unit.equals("F")) {
            FahrenheitToCelsius fahrenheit = new FahrenheitToCelsius();
            double result = fahrenheit.convert(val);
            System.out.println(val + " F = " + result + " C");
        }
        else if(unit.equals("km")) {
            KilometerToMiles kilometer = new KilometerToMiles();
            double result = kilometer.convert(val);
            System.out.println(val + " km = " + result + " mi");
        }
        else if(unit.equals("mi")) {
            MilesToKilometer miles = new MilesToKilometer();
            double result = miles.convert(val);
            System.out.println(val + " mi = " + result + " km");
        }
        else {
        System.out.println("Fehler: Einheit muss C, F, km, mi sein");
        }
        scanner.close();
    }
}