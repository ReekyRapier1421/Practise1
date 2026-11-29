package block4.pract18.task2;

import java.util.Scanner;

public class Exception2 {
    public void exceptionDemo() {
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enter an integer ");
        try {
            // Qwerty и 1.2 вызывают NumberFormatException, 0 вызывает ArithmeticException, 1 даёт 2.
            int divisor=Integer.parseInt(scanner.next());
            System.out.println(2 / divisor);
        } catch (NumberFormatException e) {
            System.out.println("Требуется целое число");
        } catch (ArithmeticException e) {
            System.out.println("Деление на ноль");
        }
    }
}
