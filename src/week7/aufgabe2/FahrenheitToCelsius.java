package week7.aufgabe2;

public class FahrenheitToCelsius extends ConversionStrategy{

    @Override
    public double convert(double value){
        return (value - 32) / 1.8;
    }
}