package block4.pract19.task2;

public class Student extends block2.pract9.task2.Student implements StudentInfo {
    public Student(String name, int id, double gpa) {
        super(name.strip(), id, gpa);
        if (name.isBlank()) {
            throw new EmptyStringException("Введите ФИО студента");
        }
    }
}
