package com.app;

import java.util.Scanner;

import com.dao.StudentDAO;
import com.model.Student;

public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Student s1 = null;

		StudentDAO dao = new StudentDAO();

		boolean light = true;

		do {

			System.out.println("Enter 1 ----> Add Student");
			System.out.println("Enter 2 ----> Delet Student");
			System.out.println("Enter 3 ----> Update Student");
			System.out.println("Enter 4 ----> Display Student");
			System.out.println("Enter 5 ----> EXIT..");

			int n = sc.nextInt();

			switch (n) {

			case 1:
				System.out.println("Enter id");
				int id = sc.nextInt();
				sc.nextLine();
				System.out.println("Enter name");
				String name = sc.nextLine();
				System.out.println("Enter marks");
				double marks = sc.nextDouble();
				s1 = new Student(id, name, marks);
				dao.addStudent(s1);
				break;

			case 2:

				System.out.println("Enter id");
				int id2 = sc.nextInt();
				dao.removeStudent(id2);

				break;

			case 3:
				System.out.println("Enter id");
				int id3 = sc.nextInt();
				sc.nextLine();
				System.out.println("Enter name");
				String name3 = sc.nextLine();
				System.out.println("Enter marks");
				double marks3 = sc.nextDouble();
				s1 = new Student(id3, name3, marks3);
				dao.updateStudent(s1);

				break;

			case 4:

				dao.readStudent();

				break;

			case 5:

				light = false;

				break;

			default:
				System.out.println("Invalid Input..");

			}

		} while (light);

	}

}
