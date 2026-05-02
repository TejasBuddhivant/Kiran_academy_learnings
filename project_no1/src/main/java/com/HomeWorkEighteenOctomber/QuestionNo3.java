package com.HomeWorkEighteenOctomber;

public class QuestionNo3 {

	//this program to count prime number from 1 to 100
	public static void main(String[] args) {
		int countp=0;
		for(int k=1;k<=100;k++) {
			int count=0;
			for(int j=1;j<=k;j++) {
				
			if(k%j==0) {
				count++;
		
			}
			}
			if(count==2) {
				countp++;
				
			}
		}
		System.out.println(countp);
	}
}
