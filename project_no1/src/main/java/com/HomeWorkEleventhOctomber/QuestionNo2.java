package com.HomeWorkEleventhOctomber;

import java.util.Scanner;

public class QuestionNo2 {

	//2. write a program print square of odd number

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the two number :");
		int num1= sc.nextInt();
		int num2= sc.nextInt();
		
		for(int k=num1;k<=num2;k++) {
			if(k%2!=0) {
				System.out.println(k*k);
			}
		}
	}
}
