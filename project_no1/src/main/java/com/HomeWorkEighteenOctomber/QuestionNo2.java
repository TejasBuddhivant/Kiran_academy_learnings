package com.HomeWorkEighteenOctomber;

import java.util.Scanner;

public class QuestionNo2 {

//	this program is write to find the buzz number : buzz number is basicaly any number that can divisible by 7 or the numbers last digit is also divisible by 7 
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER THE NUMBER");
		int no=sc.nextInt();
		int n=0;
		
		if(no%7==0) {
			while(no>0) {
				n=no%10;
				no/=10;
			}
			if(n%7==0) {
				System.out.println("The number is BUZZ");
			}
			else {
				System.out.println("The number is not BUZZ");
			}
		}
		else {
			System.out.println("The number is not BUZZ");
		}
	}
}

