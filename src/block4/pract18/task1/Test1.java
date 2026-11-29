package block4.pract18.task1;

public class Test1 {
    public static void main(String[] args) throws Exception {
        // Целочисленное деление выбрасывает ArithmeticException.
        try {
            System.out.println(2 / 0);
        } catch (ArithmeticException e) {
            System.out.println(e);
        }
        // Для double результат деления положительного числа на ноль равен Infinity.
        System.out.println(2.0 / 0.0);
        new Exception1().exceptionDemo();
    }
}
