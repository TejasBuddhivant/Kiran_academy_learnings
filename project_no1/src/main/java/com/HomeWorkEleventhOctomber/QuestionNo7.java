package com.HomeWorkEleventhOctomber;

import java.util.Scanner;

public class QuestionNo7 {

	public static void main(String[] args) {
		//7. write a program print sum of cube of odd number

		Scanner sc =new Scanner(System.in);
		
		int n1= sc.nextInt();
		int n2= sc.nextInt();
		
		int cube=0;
		int num1=n1, num2=n1+1,num3=0;
		for(int k=n1;k<=n2;k++) {
			if(k%2!=0) {
				num3=num1+num2;
				cube=num3*num3*num3;
				System.out.println(cube);
				num1=num2;
				num2=num3;
			}
		}
	}
}
