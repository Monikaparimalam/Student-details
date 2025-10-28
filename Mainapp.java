package com;

import java.util.List;
import java.util.Scanner;

public class Mainapp {

		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);
		        StudentDAO dao = new StudentDAO();

		        while (true) {
		            System.out.println("\n===== Student Management System =====");
		            System.out.println("1. Add Student");
		            System.out.println("2. View Students");
		            System.out.println("3. Update Student");
		            System.out.println("4. Delete Student");
		            System.out.println("5. Exit");
		            System.out.print("Enter your choice: ");
		            int choice = sc.nextInt();

		            switch (choice) {
		                case 1:
		                    System.out.print("Enter Name: ");
		                    String name = sc.next();
		                    System.out.print("Enter Age: ");
		                    int age = sc.nextInt();
		                    System.out.print("Enter City: ");
		                    String city = sc.next();
		                    dao.addStudent(new Student(name, age, city));
		                    break;

		                case 2:
		                    List<Student> list = dao.getAllStudents();
		                    for (Student s : list) {
		                        System.out.println(s.getId() + " " + s.getName() + " " + s.getAge() + " " + s.getCity());
		                    }
		                    break;

		                case 3:
		                    System.out.print("Enter ID to Update: ");
		                    int idU = sc.nextInt();
		                    System.out.print("Enter New Name: ");
		                    name = sc.next();
		                    System.out.print("Enter New Age: ");
		                    age = sc.nextInt();
		                    System.out.print("Enter New City: ");
		                    city = sc.next();
		                    dao.updateStudent(idU, name, age, city);
		                    break;

		                case 4:
		                    System.out.print("Enter ID to Delete: ");
		                    int idD = sc.nextInt();
		                    dao.deleteStudent(idD);
		                    break;

		                case 5:
		                    System.out.println("🚀 Exiting...");
		                    System.exit(0);

		                default:
		                    System.out.println("Invalid Choice!");
		            }
		        }
		    }
		

	}

