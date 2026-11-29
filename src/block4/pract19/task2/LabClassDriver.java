package block4.pract19.task2;

public class LabClassDriver {
    public static void main(String[] args) {
        LabClass group=new LabClass(
                new Student("Гарибян Эдмон Арменович", 1, 4.9),
                new Student("Леонид Васильев Васильевич", 2, 4.2));
        new LabClassUI(group).run();
    }
}
