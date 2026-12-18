package week7.aufgabe2;

public class KilometerToMiles extends ConversionStrategy{

    @Override
    public double convert(double value){
        return value / 1.609344;
    }
}