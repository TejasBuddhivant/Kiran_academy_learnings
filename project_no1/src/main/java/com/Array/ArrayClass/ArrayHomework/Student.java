package com.Array.ArrayClass.ArrayHomework;

import java.util.Scanner;

/* 3. create a class Student--check--
	- define a properties of Student --check--
	- properties -> --check--
	- used encapsulation --check--
	- define a non-parameterized constructor--check-- 
	- define a parameterized constructor --check--
	- define a method to accept properties --check--
	- define a method to show properties --check--
	- define an array of Student - with size 10 --check--
	- define a method to accept properties in Student array --check--
	- define a method to show properties from Student array --check--
	- define a method to sort Student array by age from lower or higher--check--

- create a class StudentMain 
	- define a main() method 
	- create 5 object of Student class and call corresponding method 

Note -: when you create object of Student class that object immediately store into Student Array

- create a class StudentDemo
	- define a main() method 
	- show following option 
		1. Add Student --check
		2. Show All Student Record --check--
		3. Search Student Record --check--
		4. Update Student Record --check--
		5. Delete Student Record 
		6. Exit */
public class Student {
	private int StudentNo;
	private String StudentName;
	private int StudentAge;
	private double StudentFees;
	private static Student arr[]= new Student[4];
	private static Student newArr[]=new Student[arr.length-1];

	
	
	//Here we are declaring constructor and para-meterised constructor
	public Student(int SNo,String SName,double StudentFees, int Sage,int arrIndex) {
		arr[arrIndex].setStudentName(SName);
		arr[arrIndex].setStudentAge(Sage);
		arr[arrIndex].setStudentFees(StudentFees);
		arr[arrIndex].setStudentNo(SNo);
	}
	public Student() {
		
	}
	
	//here we are writing main code and methods
	public void AcceptStudentProperties() {
		
		Scanner scanner= new Scanner(System.in);
		System.out.println("-------Welcome to Student Record Manager------");
		System.out.println("Enter Student Id	:");
		setStudentNo(scanner.nextInt());
		System.out.println("Enter Name of Student	:");
		setStudentName(scanner.next());
		System.out.println("Enter Student Age	:");
		setStudentAge(scanner.nextInt());
		System.out.println("Enter Student Fees Ammount	:");
		setStudentFees(scanner.nextDouble());
		System.out.println("User rgistration has been completed");
		System.out.println("-----------------------------------");
		
	
	}
	
	public void ShowStudentProperties() {
		System.out.println("Student Records :-");
		System.out.println("Student ID	:"+getStudentNo());
	    System.out.println("Student Name	:"+getStudentName());   
	    System.out.println("Student Age	:"+getStudentAge());
	    System.out.println("Student Fees	:"+getStudentFees());
	}
	
	//here we are writing the array method for showing and accepting multiple Student in array
//	1. Add Student 
	public void AcceptStudentArray() {
		for(int i=0;i<arr.length;i++) {
			arr[i]=new Student();
			arr[i].AcceptStudentProperties();
		}
	}
	public static void ShowStudentArrayforObj() {
		for(int i=0;i<arr.length;i++) {
			arr[i].ShowStudentProperties();
		}
	}
//	2. Show All Student Record 
	public void ShowStudentArray(Student arr[]) {
		for(int i=0;i<arr.length;i++) {
			arr[i].ShowStudentProperties();
		}
	}
	
	//here we are sorting the array by the Student age from lower to higher
	public void SortingArrayFromLtoH() {
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i].getStudentAge()>arr[j].getStudentAge()) {
					Student j1= arr[i];
					arr[i]=arr[j];
					arr[j]=j1;
				}
			}
		}
		ShowStudentArray(arr);
	}
	//here we are creating method for finding the student record from the array

// 3	 Search Student Record 
	public void FindStudent(int StudentNo) {
		for(int i=0;i<arr.length;i++) {
			if(arr[i].getStudentNo()==StudentNo) {
				System.out.println("------------------------");
				System.out.println("--Student Record Found--");
				System.out.println("------------------------");
				arr[i].ShowStudentProperties();
				System.out.println("------------------------");
			}
			else {
				System.err.println("----------------------------");
				System.err.println("- Student Record Not-Found -");
				System.err.println("----------------------------");
			}
		}
	}
//	4. Update Student Record 
	public void UpdateStudent(int Sno) {
		for(int i=0;i<arr.length;i++) {
			if(arr[i].getStudentNo()==Sno) {
				FindStudent(Sno);
				arr[i]=new Student();
				arr[i].AcceptStudentProperties();
			}
			else {
				FindStudent(Sno);
			}
		}
	}
//	5. Delete Student Record 
	public void DeleteStudent(int Sno) {
//		for(int i=0;i<arr.length;i++) {
//			if(arr[i].getStudentNo()==Sno) {
//				FindStudent(Sno);
//				
//				System.arraycopy(arr, i, StudentName, Sno, i);
//			}
//			else {
//				FindStudent(Sno);
//			}
//		}
//		for(int i=0;i<coun;i++) {
//			if(arr[i].getStudentNo()==Sno) {
//				for
//			}
//		}
		System.out.println("Function in Progress :)");
	}
	//here are getters and setters
	public int getStudentNo() {
		return StudentNo;
	}
	public void setStudentNo(int studentNo) {
		StudentNo = studentNo;
	}
	public String getStudentName() {
		return StudentName;
	}
	public void setStudentName(String studentName) {
		StudentName = studentName;
	}
	public int getStudentAge() {
		return StudentAge;
	}
	public void setStudentAge(int studentAge) {
		StudentAge = studentAge;
	}
	public double getStudentFees() {
		return StudentFees;
	}
	public void setStudentFees(double studentFees) {
		StudentFees = studentFees;
	}



}
