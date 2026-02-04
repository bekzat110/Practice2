package KISS;

public class KissMain {

    public static void main(String[] args) {

        int[] numbers = { -3, 5, 0, 8, -1 };
        Numbers.printPositive(numbers);

        Calculator calculator = new Calculator();
        System.out.println(calculator.divide(10, 2));
        System.out.println(calculator.divide(10, 0));
    }
}
