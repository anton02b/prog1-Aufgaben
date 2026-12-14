package week5;

public class WhileLoopDemo {
    public static void main(String[] args) {

        String[] numbers2;
        numbers2 = new String[]{"eins", "zwei", "drei", "vier", "fünf"};

        int i1 = 0;
        int i2 = 4;

        System.out.println("Forwards:");

        while (i1 < numbers2.length){
            System.out.println(numbers2[i1]);
            i1++;
        }

        System.out.println();
        System.out.println("Backwards:");

        while (i2 >= 0){
            System.out.println(numbers2[i2]);
            i2--;
        }





    }
}
