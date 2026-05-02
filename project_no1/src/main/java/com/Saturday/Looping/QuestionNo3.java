package com.Saturday.Looping;

public class QuestionNo3 {
	//program to find sum of digit of number 
public void SumOfDigit(int no) {
	int n=1;
	int sum=0;
	while(no>0) {
		n=no%10;
		
		System.out.println(n);
		sum+=n;
		no/=10;
		
	}
	System.out.println(sum);
}
public static void main(String[] args) {
	QuestionNo3 o1= new QuestionNo3();
	o1.SumOfDigit(123);
}
}
