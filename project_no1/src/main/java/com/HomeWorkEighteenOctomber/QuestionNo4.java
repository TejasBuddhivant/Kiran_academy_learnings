package com.HomeWorkEighteenOctomber;

import java.util.Scanner;

public class QuestionNo4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER THE NUMBER TO CHECK IS IT SPECIAL OR NOT :");
		int no=sc.nextInt();
		int no2=no;
		int n=0;
		int sum=0 ;
		int product=1;
		while(no>0) {
			n=no%10;
			sum+=n;
			no/=10;
		}
		while(no2>0) {
			n=no2%10;
			product*=n;
			no2/=10;
		
		}
		System.out.println(product);
		System.out.println(sum);
		
		if(sum==product) {
			System.out.println("This No is Special : "+sum+" = "+product);
		}
		else {
			System.err.println("This No is NOT Special : "+sum+" = "+product);
		}
		
	}
}
