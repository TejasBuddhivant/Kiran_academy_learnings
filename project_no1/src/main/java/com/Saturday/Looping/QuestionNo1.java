package com.Saturday.Looping;

import java.util.Scanner;

public class QuestionNo1 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Number :");
		int UserNo=sc.nextInt();
		for(int i=UserNo;i>=1;i--) {
			System.out.println(i);
		}
	}
}
