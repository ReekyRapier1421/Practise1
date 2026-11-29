package block4.pract18.task3;

import java.util.Scanner;

public class Exception3 {
    public void exceptionDemo() {
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enter an integer ");
        try {
            // Qwerty и 1.2 вызывают NumberFormatException, 0 вызывает ArithmeticException, 1 даёт 2.
            int divisor=Integer.parseInt(scanner.next());
            System.out.println(2 / divisor);
        } catch (Exception e) {
            // Если поставить этот catch первым, последующие частные catch недостижимы.
            System.out.println(e);
        }
    }
}
