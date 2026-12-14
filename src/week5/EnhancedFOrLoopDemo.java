package week5;

public class EnhancedFOrLoopDemo {
    public static void main(String[] args) {

        String[] numbers3;
        numbers3 = new String[]{"eins", "zwei", "drei", "vier", "fünf"};

        System.out.println("Forwards:");

        for (String number : numbers3) {
            System.out.println(number);
        }
    }
}
