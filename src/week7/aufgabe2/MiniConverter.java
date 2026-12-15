package week7.aufgabe2;

import java.util.Scanner;

public class MiniConverter extends ConversionStategy{
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        MiniConverter converter = new MiniConverter();

        System.out.println("Eingabe Einheit (C, F, km, mi):");
        String E1 = scanner.next();

        System.out.println("Eingabe Wert:");
        double val = scanner.nextDouble();

        if (E1.equals("C")){
            CelsiusToFahrenheit celsius = new CelsiusToFahrenheit();
            double result = celsius.convert(val);
            System.out.println(val + " C = " + result + " F");
        }
        else if(E1.equals("F")){
            FahrenheitToCelsius fahrenheit = new FahrenheitToCelsius();
            double result = fahrenheit.convert(val);
            System.out.println(val + " F = " + result + " C");
        }
        else if(E1.equals("km")){
            KilometerToMiles kilometer = new KilometerToMiles();
            double result = kilometer.convert(val);
            System.out.println(val + " km = " + result + " mi");
        }
        else if(E1.equals("mi")){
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