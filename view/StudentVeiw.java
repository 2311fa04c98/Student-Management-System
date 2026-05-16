package view;

import model.student;
import java.util.Collection;
public class StudentVeiw {
	    public void printStudentDetails(student s ) {
	        if (s != null) {
	            System.out.println("Student Details:");
	            System.out.println("ID: " + s.getId());
	            System.out.println("Name: " + s.getName());
	            System.out.println("Age: " + s.getAge());
	        } else {
	            System.out.println("Student not found.");
	        }
	    }

	    public void printAllStudents(Collection<student> students) {
	        if (students.isEmpty()) {
	            System.out.println("No students found.");
	            return;
	        }
	        System.out.println("Student List:");
	        for (student s : students) {
	            System.out.println("ID: " + s.getId() + ", Name: " + s.getName() + ", Age: " + s.getAge());
	        }
	    }

	    public void printMessage(String message) {
	        System.out.println(message);
	    }
	}



