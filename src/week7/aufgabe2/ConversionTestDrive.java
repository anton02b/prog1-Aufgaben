package week7.aufgabe2;

public class ConversionTestDrive {
    public static void main(String[] args){

    CelsiusToFahrenheit celsius = new CelsiusToFahrenheit();
    FahrenheitToCelsius fahrenheit = new FahrenheitToCelsius();
    KilometerToMiles kilometer = new KilometerToMiles();
    MilesToKilometer miles = new MilesToKilometer();

    test(32, celsius.convert(0));
    test(-40., celsius.convert(-40));

    test(0, fahrenheit.convert(32));
    test(100, fahrenheit.convert(212));

    test(1, kilometer.convert(1.609344));
    test(0, kilometer.convert(0));

    test(1.609344, miles.convert(1));
    test(0, miles.convert(0));

    }
    public static void test(double expected, double actual) {
        if (Math.abs(expected - actual) < 0.000001d) {
            System.out.println("OK Expected: " + expected + " - Actual: " + actual);
        } else {
            System.out.println("<> Expected: " + expected + " - Actual: " + actual);
        }
    }
}
