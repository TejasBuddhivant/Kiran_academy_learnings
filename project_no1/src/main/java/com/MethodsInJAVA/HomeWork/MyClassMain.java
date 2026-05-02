package com.MethodsInJAVA.HomeWork;

import java.util.Scanner;

public class MyClassMain {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("ENTER YOUR DEATIS");
		MyDetails a =new MyDetails();
		System.out.println("ENTER AGE :");
		int age =sc.nextInt();
		System.out.println("ENTER NAME");
		String name = sc.next();
		System.out.println("ENTER QULIFICATION");
		String Qulify= sc.next();
		
		a.AcceptDetails(age,name, Qulify);
		
	
		a.AcceptMarks();
		
		System.out.println("---------------------------");
		a.Showdetails();
		
	}
}
