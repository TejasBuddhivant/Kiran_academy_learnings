package com.HomeWorkEleventhOctomber;
import java.util.Scanner;

public class QuestionNo5 {
//5. write a program print cube of even number

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter two numbers :");
		int n1=sc.nextInt();
		int n2= sc.nextInt();
		
		int cube=0;
		for(int k=n1;k<=n2;k++) {
			if(k%2==0) {
				cube=k*k*k;
				System.out.println(cube);
			}
				
		}
		
	}
}
