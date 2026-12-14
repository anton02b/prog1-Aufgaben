package week5;

public class ForLoopDemo {
    public static void main(String[] args) {

        String[] numbers1;
        numbers1 = new String[]{"eins", "zwei", "drei", "vier", "fünf"};

        System.out.println("Forwards:");

        for (int i = 0; i < numbers1.length; i++) {
            System.out.println(numbers1[i]);
        }

        System.out.println();
        System.out.println("Backwards:");

        for (int i = 4; i >= 0; i--) {
            System.out.println(numbers1[i]);
        }

    }
}
