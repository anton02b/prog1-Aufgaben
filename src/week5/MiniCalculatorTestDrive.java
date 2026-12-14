package week5;

public class MiniCalculatorTestDrive {
    public static void main(String[] args) {

        MiniCalculator calculator = new MiniCalculator();

        test(15, calculator.add(10, 5));
        test(2, calculator.div(10, 5));

        // Extra
        test(5, calculator.sub(10, 5));
        test(50, calculator.mul(10, 5));
    }

    public static void test(double expected, double actual) {
        if (Math.abs(expected - actual) < 0.000001d) {
            System.out.println("OK Expected: " + expected + " - Actual: " + actual);
        } else {
            System.out.println("<> Expected: " + expected + " - Actual: " + actual);
        }
    }
}
