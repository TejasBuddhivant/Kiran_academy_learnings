package com.String.Homework;

public class QuestionNo6 {
public void IsPalindrome(String s) {
	int start=0, end=s.length()-1;
	boolean isPalen=true;
	while(start>end) {
		if(s.charAt(start)!=s.charAt(end)) {
			isPalen=false;
		}
	}
	if(isPalen==true) {
		System.out.println("Palindrome");
	}
	else {
		System.out.println("Not Palindrome");
	}
	
}
}
