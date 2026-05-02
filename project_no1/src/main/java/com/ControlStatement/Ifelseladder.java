package com.ControlStatement;

import java.util.Scanner;



public class Ifelseladder {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter your marks");
		
		int marks=sc.nextInt();
		if (marks >=75)
			System.out.println("you got A1 grade");
		else if (marks>=65 && marks<75)
			System.out.println("You got A2 grade");
		else if (marks>= 55 && marks < 65)
			System.out.println("You got B1 grade");
		else if (marks>=45 && marks < 55)
			System.out.println("You got B2 grade");
		else
			System.out.println("You are failed in the exam");
		
		}
	}


