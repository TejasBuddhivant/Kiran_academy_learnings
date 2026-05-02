package com.HomeWorkEighteenOctomber;

import java.util.Scanner;

public class QuestionNo5 {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("ENTER ONE NUMBER :");
	int prime= sc.nextInt();

	int n=0;
	int reverse=0;
	
	for(int k=1;k<=prime;k++)
	{
		if(prime%k==0) {
			System.out.println("its prime");
			
			while(prime>0) {
				n=prime%10;
				reverse=(reverse*10)+n;
				prime/=10;
			}
			System.out.println(reverse);
			if(reverse%k==0) {
				System.out.println("THE NUMBER IS TWISTED PRIME ALSO : "+reverse);
			}
		}
	}
}
}
