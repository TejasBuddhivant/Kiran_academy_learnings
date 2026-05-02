package com.MethodsInJAVA.HomeWork;

import java.util.Scanner;



public class QuestionNo2EmployeeD {
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	System.out.println("ENTER EMPLOYEE DETAILS :");
	System.out.println("Enter employee id");
	int id=sc.nextInt();
	System.out.println("Enter employee name");
	String name=sc.next();
	System.out.println("Enter employee designation");
	String edes=sc.next();
	System.out.println("Enter employee salary");
	double esal=sc.nextDouble();
	
	EmployeeDetails e =new EmployeeDetails();
	e.AcceptDetails(id, name, edes, esal);
	e.ShowDetails();
}
}
