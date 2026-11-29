package block4.pract19.task2;

public class LabClassDriver {
    public static void main(String[] args) {
        LabClass group = new LabClass(
                new Student("Иванов Иван Иванович", 1, 4.3),
                new Student("Петров Пётр Петрович", 2, 4.8));
        new LabClassUI(group).run();
    }
}
