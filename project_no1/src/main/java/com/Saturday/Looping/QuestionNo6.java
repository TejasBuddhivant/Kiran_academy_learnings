package com.Saturday.Looping;

import java.util.Scanner;

//check the number is paliendrom or not
public class QuestionNo6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("ENTER THE NUMBER :");
		int y= sc.nextInt();
		int n=0;
		int rev=0;
		int no2=y;
		while(y>0) {
			n=y%10;
			y/=10;
			rev=(rev*10)+n;
		}
		if(rev==no2) {
			System.out.println(no2+" its the paliendrom");
		}
		else {
			System.out.println(no2+" its not paliendrom");
		}
	}
}

