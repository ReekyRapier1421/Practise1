package block4.pract19.task2;

import java.util.Scanner;

public class LabClassUI {
    private final LabClass group;

    public LabClassUI(LabClass group) {
        this.group = group;
    }

    public void run() {
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.println("1 — сортировка по среднему баллу, 2 — поиск по ФИО, 0 — выход");
            if (!input.hasNextLine()) {
                return;
            }
            switch (input.nextLine()) {
                case "0" -> { return; }
                case "1" -> {
                    for (StudentInfo student : group.sortByGpa()) {
                        System.out.println(student);
                    }
                }
                case "2" -> {
                    System.out.println("Введите ФИО");
                    if (!input.hasNextLine()) {
                        return;
                    }
                    try {
                        System.out.println(group.find(input.nextLine()));
                    } catch (StudentNotFoundException | EmptyStringException e) {
                        System.out.println(e.getMessage());
                    }
                }
                default -> System.out.println("Неизвестная команда");
            }
        }
    }
}
