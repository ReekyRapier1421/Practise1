package block4.pract18.task8;

import java.util.Scanner;

public class ThrowsDemo {
    public String getDetails(String key) throws Exception {
        if (key.isEmpty()) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }

    public void printDetails(String key) throws Exception {
        System.out.println(getDetails(key));
    }

    public void getKey() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Введите ключ");
            if (!scanner.hasNextLine()) {
                return;
            }
            try {
                printDetails(scanner.nextLine());
                return;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
