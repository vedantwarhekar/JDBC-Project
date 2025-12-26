package com.example.studentapp.controller;

import java.util.Scanner;

import com.example.studentapp.model.Student;
import com.example.studentapp.service.StudentService;

public class StudentController {
	private StudentService service = new StudentService();
    private Scanner sc = new Scanner(System.in);

    public void startApp() {
        while (true) {
            System.out.println("\n=== Student Management ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Get Student By ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 : addStudent();
                case 2 : viewAll();
                case 3 : getById();
                case 4 : updateStudent();
                case 5 : deleteStudent();
                case 0 : { System.out.println("Exiting..."); return; }
                default : System.out.println("Invalid choice!");
            }
        }
    }

    private void addStudent() {
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Age: ");
        int age = sc.nextInt();

        boolean res = service.addStudent(new Student(name, email, age));
        System.out.println(res ? "Added Successfully!" : "Failed to add.");
    }

    private void viewAll() {
        service.getAllStudents().forEach(System.out::println);
    }

    private void getById() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        System.out.println(service.getStudentById(id));
    }

    private void updateStudent() {
        System.out.print("ID to update: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Age: ");
        int age = sc.nextInt();

        boolean res = service.updateStudent(new Student(id, name, email, age));
        System.out.println(res ? "Updated Successfully!" : "Failed to update.");
    }

    private void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();
        boolean res = service.deleteStudent(id);
        System.out.println(res ? "Deleted Successfully!" : "Failed to delete.");
    }
}
