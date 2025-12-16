package service;

import model.Student;
import java.util.ArrayList;
import java.util.List;

public class StudentService {

    private final List<Student> students;

    public StudentService() {
        this.students = new ArrayList<>();
        students.add(new Student(1, "student1@example.com"));
        students.add(new Student(2, "student2@example.com"));
    }

    public List<Student> getAllStudents() {
        return students;
    }
}
