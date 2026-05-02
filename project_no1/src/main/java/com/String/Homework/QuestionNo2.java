package com.String.Homework;

import java.util.Scanner;

public class QuestionNo2 {
	public void CheckVowels(String s) {
		String s1= s.toLowerCase();
		
		for(int i=0;i<s.length();i++) {
			if(s1.charAt(i)==('a')) {
				System.out.println("a");
			}
			else if(s1.charAt(i)==('e')) {
				System.out.println("e");

			}
			else if(s1.charAt(i)==('i')) {
				System.out.println("i");

			}
			else if(s1.charAt(i)==('o')) {
				System.out.println("o");

			}
			else if(s1.charAt(i)==('u')) {
				System.out.println("u");
			}
		}
	}
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	QuestionNo2 a= new QuestionNo2();
	System.out.println("Enter Name :");
	String newsc= sc.next();
	System.out.println(newsc);
	a.CheckVowels(newsc);
	
	
}
}
