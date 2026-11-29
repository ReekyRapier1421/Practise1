package block4.pract19.task1;

import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) throws Exception {
        Scanner scanner=new Scanner(System.in);
        System.out.println("введите ФИО");
        String name=scanner.nextLine();
        System.out.println("введите ИНН");
        try {
            new Checkout().placeOrder(name, scanner.nextLine().strip());
        } catch (InvalidInnException e) {
            System.out.println(e.getMessage());
        }
    }
}
