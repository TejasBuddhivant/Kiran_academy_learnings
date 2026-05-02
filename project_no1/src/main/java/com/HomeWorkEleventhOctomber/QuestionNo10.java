package com.HomeWorkEleventhOctomber;

import java.util.Scanner;

public class QuestionNo10 {

	public static void main(String[] args) {
		//10. write a program print product of square of odd number

		Scanner sc = new Scanner(System.in);
		
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		int square =0;
		int pro=1;
		int n1=num1,n2=num1+1,n3=0;
		for(int k= num1;k<=num2;k++) {
			if(k%2!=0) {
				n3=n1*n2;
				square=n3*n3;
				pro*=square;
				System.out.println(pro);
				n1=n2;
				n2=n3;
			}
		}
	}
}
