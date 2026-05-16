package Controller;

import model.student;
import view.StudentVeiw;

import java.util.ArrayList;
import java.util.List;

public class StudentController {
    private List<student> students = new ArrayList<>();
    private StudentVeiw view;

    public StudentController(StudentVeiw view) {
        this.view = view;
    }

    public void addStudent(int id, String name, int age) {
        if (getStudentById(id) != null) {
            view.printMessage("Student with ID " + id + " already exists.");
            return;
        }
        student s = new student();
        s.setId(id);
        s.setName(name);
        s.setAge(age);
        students.add(s);
        view.printMessage("Student added successfully.");
    }

    public student getStudentById(int id) {
        for (student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    public void viewStudent(int id) {
        student s = getStudentById(id);
        view.printStudentDetails(s);
    }

    public void updateStudent(int id, String name, int age) {
        student s = getStudentById(id);
        if (s == null) {
            view.printMessage("Student not found.");
            return;
        }
        s.setName(name);
        s.setAge(age);
        view.printMessage("Student updated successfully.");
    }

    public void deleteStudent(int id) {
        student s = getStudentById(id);
        if (s == null) {
            view.printMessage("Student not found.");
            return;
        }
        students.remove(s);
        view.printMessage("Student deleted successfully.");
    }

    public void listStudents() {
        view.printAllStudents(students);
    }
}
