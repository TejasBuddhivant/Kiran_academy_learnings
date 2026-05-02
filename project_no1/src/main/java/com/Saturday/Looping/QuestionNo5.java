package com.Saturday.Looping;

public class QuestionNo5 {
public void ReverseNumber(int no) {
	int rev=0;
	while(no>0) {
		int n= no%10;
		no/=10;
		rev=(rev*10)+n;
	}
	System.out.println(rev);
}
public static void main(String[] args) {
	QuestionNo5 o1= new QuestionNo5();
	o1.ReverseNumber(123);
}
}
