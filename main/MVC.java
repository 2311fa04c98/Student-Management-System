package main;
import Controller.StudentController;
import view.StudentVeiw;
import java.util.Scanner;

public class MVC {
	   public static void main(String[] args) {
	        StudentVeiw view = new StudentVeiw();
	        StudentController controller = new StudentController(view);
	        Scanner sc = new Scanner(System.in);

	        int choice;
	        do {
	            System.out.println("\n1. Add Student\n2. View Student\n3. Update Student\n4. Delete Student\n5. List Students\n6. Exit");
	            System.out.print("Choose: ");
	            choice = sc.nextInt();
	            sc.nextLine(); // consume newline

	            switch (choice) {
	                case 1:
	                    System.out.print("ID: ");
	                    int id = sc.nextInt();
	                    sc.nextLine();
	                    System.out.print("Name: ");
	                    String name = sc.nextLine();
	                    System.out.print("Age: ");
	                    int age = sc.nextInt();
	                    controller.addStudent(id, name, age);
	                    break;
	                case 2:
	                    System.out.print("ID: ");
	                    id = sc.nextInt();
	                    controller.viewStudent(id);
	                    break;
	                case 3:
	                    System.out.print("ID: ");
	                    id = sc.nextInt();
	                    sc.nextLine();
	                    System.out.print("New Name: ");
	                    name = sc.nextLine();
	                    System.out.print("New Age: ");
	                    age = sc.nextInt();
	                    controller.updateStudent(id, name, age);
	                    break;
	                case 4:
	                    System.out.print("ID: ");
	                    id = sc.nextInt();
	                    controller.deleteStudent(id);
	                    break;
	                case 5:
	                    controller.listStudents();
	                    break;
	                case 6:
	                    System.out.println("Goodbye!");
	                    break;
	                default:
	                    System.out.println("Invalid choice.");
	            }
	        } while (choice != 0);

	        sc.close();
	    }
	}



