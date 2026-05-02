package com.HomeWorkEleventhOctomber;

import java.util.Scanner;

public class QuestionNo3 {

//	3. write a program print square of even number

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number :");
		int n1= sc.nextInt();
		int n2= sc.nextInt();
		for(int k=n1;k<=n2;k++) {
			if(k%2==0) {
				System.out.println(k*k);
			}
		}
		
	}
}
