package com.HomeWorkEleventhOctomber;

import java.util.Scanner;

public class QuestionNo8 {

	//8. write a program print sum of square of even number

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		
		System.out.println("enter two number :");
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		
		int square =0;
		int n1=num1,n2=num1+1,n3=0;
		for(int k=num1;k<=num2;k++) {
			if(k%2==0) {
				n3=n1+n2;
				square=n3*n3;
				System.out.println(square);
				n1=n2;
				n2=n3;
			}
		}
	}
}
