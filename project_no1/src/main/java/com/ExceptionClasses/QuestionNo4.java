package com.ExceptionClasses;

import java.util.Scanner;

public class QuestionNo4 {
public static void main(String[] args) {
	QuestionNo4 s= new QuestionNo4();
	s.Division();
}

public void Division(){
	try {
	Scanner sc= new Scanner(System.in);
	int a,b;
	System.out.println("enter First number");
	a=sc.nextInt();
	System.out.println("enter Second Number ");
	b=sc.nextInt();
	int res= a/b;
	System.out.println("division is "+res);
	}
	
	catch(ArithmeticException e) {
		System.out.println(e.getMessage());
	}
}}
