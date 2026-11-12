package block3.pract17.task2;

import java.util.Scanner;

public class Student {
    private String surname;
    private String name;
    private int age;
    public Student next;
    public Student prev;

    public void read(Scanner sc) {
        System.out.print("Фамилия");
        surname=sc.next();
        System.out.print("Имя");
        name=sc.next();
        System.out.print("Возраст");
        age=sc.nextInt();
    }

    public void print() {
        System.out.println(surname+" "+name+", возраст "+age);
    }
}
