package block4.pract18.task7;

import java.util.Scanner;

public class ThrowsDemo {
    public String getDetails(String key) throws Exception {
        if (key.isEmpty()) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }

    public void printDetails(String key) throws Exception {
        try {
            System.out.println(getDetails(key));
        } catch (Exception e) {
            // Повторный throw требует объявления проверяемого исключения.
            throw e;
        }
    }

    public void getKey() throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите ключ");
        printDetails(scanner.nextLine());
    }
}
