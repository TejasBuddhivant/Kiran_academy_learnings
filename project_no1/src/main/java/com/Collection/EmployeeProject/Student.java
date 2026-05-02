package com.Collection.EmployeeProject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Student {
	
		public Scanner scan = new Scanner(System.in);
		ArrayList<String> list1 = new ArrayList<>();

		// Method to store the Student name into ArrayList
		public void store_Sname() {

			System.out.println("Enter numbers of the student you want to store ");
			int count = scan.nextInt();
			scan.nextLine();

			for (int i = list1.size(); i < count; i++) { // .Size method for the loop
				System.out.println(" Enter the name for the students");
				String input = scan.nextLine();
				list1.add(input);

			}

		}

		// Method to print the Students list in the Ascending order
		public void printAscending() {
			Collections.sort(list1);
			System.out.println(list1);

		}

		public static void main(String[] args) {
			
			Student  s1 =  new Student();
			s1.store_Sname();
			s1.printAscending();

		}
	
}
