package com.Saturday.Looping;

public class QuestionNo4 {
	//program to find count digit of number 
public void CountOfDigit(int no) {
	int n=1;
	int count=0;
	while(no>0) {
		n=no%10;
		
//		System.out.println(n);
		count++;
		no/=10;
		
	}
	System.out.println(count);
}
public static void main(String[] args) {
	QuestionNo4 o1= new QuestionNo4();
	o1.CountOfDigit(123);
}
}

