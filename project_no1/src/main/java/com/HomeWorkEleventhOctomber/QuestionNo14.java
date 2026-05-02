package com.HomeWorkEleventhOctomber;

import java.util.Scanner;

public class QuestionNo14 {

	//14. write a program to print product of digit of number 

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int y= sc.nextInt();
		int n= 1;
		int product=1;
	
		while(y>0) {
			n=y%10;
		
			product*=n;
			y=y/10;
		
	}
		System.out.println(product);
}
}
