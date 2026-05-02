package com.ControlStatement;

import java.util.Scanner;

public class IfStatmentInJava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int age;
		age=sc.nextInt();
		if (age>=18) {
			System.out.println("you can vote");
		}
		else {
			System.out.println("you can't vote");
		}
	}

}
