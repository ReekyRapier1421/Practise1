package block4.pract19.task2;

import java.util.Arrays;
import java.util.Comparator;

public class LabClass {
    private final StudentInfo[] students;

    public LabClass(StudentInfo... students) {
        this.students = students.clone();
    }

    public StudentInfo find(String name) throws StudentNotFoundException {
        if (name.isBlank()) {
            throw new EmptyStringException("Введите ФИО студента");
        }
        for (StudentInfo student : students) {
            if (student.getName().equalsIgnoreCase(name.strip())) {
                return student;
            }
        }
        throw new StudentNotFoundException("Студент не найден: " + name);
    }

    public StudentInfo[] sortByGpa() {
        Arrays.sort(students, Comparator.comparingDouble(StudentInfo::getGpa).reversed());
        return students.clone();
    }
}
