package week7.aufgabe2;

public class CelsiusToFahrenheit extends ConversionStategy{

    @Override
    public double convert(double value){
        return value * 1.8 + 32;
    }
}
