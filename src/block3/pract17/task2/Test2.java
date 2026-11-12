package block3.pract17.task2;

import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        Group group=new Group();
        int choice;

        System.out.println("Двусвязный список");
        do {
            System.out.println();
            System.out.println("1добавить студента");
            System.out.println("2удалить студента");
            System.out.println("3показать студента");
            System.out.println("4показать весь список");
            System.out.println("5очистить список");
            System.out.println("6проверить список на пустоту");
            System.out.println("0выход");
            System.out.print("Выбор: ");
            choice=sc.nextInt();

            switch (choice) {
                case 1:
                    Student s=new Student();
                    s.read(sc);
                    group.add(s);
                    break;
                case 2:
                    System.out.print("Номер студента");
                    if (group.remove(sc.nextInt())) {
                        System.out.println("Студент удалён");
                    }
                    else {
                        System.out.println("Нет студента с таким номером");
                    }
                    break;
                case 3:
                    System.out.print("Номер студента");
                    group.printElement(sc.nextInt());
                    break;
                case 4:
                    group.printAll();
                    break;
                case 5:
                    group.clear();
                    System.out.println("Список очищен");
                    break;
                case 6:
                    if (group.isEmpty()) {
                        System.out.println("Список пуст");
                    }
                    else {
                        System.out.println("Список не пуст");
                    }
                    break;
                case 0:
                    break;
                default:
                    System.out.println("неверный пункт");
            }
        } while (choice!=0);
    }
}
