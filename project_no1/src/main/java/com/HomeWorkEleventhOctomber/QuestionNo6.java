package com.HomeWorkEleventhOctomber;

import java.util.Scanner;

public class QuestionNo6 {

//6. write a program print sum of square of odd number
	public static void main(String[] args) {
		
	
Scanner sc= new Scanner(System.in);

System.out.println("Enter two no :");
int n1= sc.nextInt();
int n2= sc.nextInt();
int num1=n1,num2=n1+1,num3=0;
int sum=0;

for(int k=n1;k<=n2;k++) {
	if(k%2!=0) {
		num3=num1+num2;
		sum=num3*num3;
		System.out.println(sum);
		num1=num2;
		num2=num3;
}

}
}
}