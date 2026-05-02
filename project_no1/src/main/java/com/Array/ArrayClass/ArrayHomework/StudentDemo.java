package com.Array.ArrayClass.ArrayHomework;

import java.util.Scanner;
public class StudentDemo {
	Student s1= new Student();
	Scanner sc= new Scanner(System.in);
public void ChooseOperation() {
	System.out.println("Welcome :");
	System.out.println("\r\n		1. Add Student.\r\n"
			+ "		2. Show All Student Record.\r\n"
			+ "		3. Search Student Record.\r\n"
			+ "		4. Update Student Record.\r\n"
			+ "		5. Delete Student Record.\r\n"
			+ "		6. Exit ");
	int key= sc.nextInt();
	
switchCase(key);
}
public void switchCase(int key) {
	
	switch (key) {
	case 1: {
		s1.AcceptStudentArray();
		ChooseOperation();
		break;
	}
	case 2: {
		s1.SortingArrayFromLtoH();
		ChooseOperation();
		break;
	}
	case 3: {
		System.out.println("Enter Student No you want to find	:");
		s1.FindStudent(sc.nextInt());
		ChooseOperation();
		break;
	}
	case 4: {
		System.out.println("Enter Student No to update");
		s1.UpdateStudent(sc.nextInt());
		ChooseOperation();
		break;
	}
	case 5: {
		System.out.println("Enter Student No to Delete");
		s1.DeleteStudent(sc.nextInt());
		ChooseOperation();
		break;
	}
	case 6: {
		System.out.println("Exited succesfully");
		break;
	
	}
	default:
		System.err.println("error");
	}
}
public static void main(String[] args) {
	StudentDemo op= new StudentDemo();
op.ChooseOperation();

}
}
