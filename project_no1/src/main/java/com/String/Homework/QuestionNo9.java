package com.String.Homework;

public class QuestionNo9 {
public void ToLowerCase(String s) {
	String s1="";
	char ch=' ';
	for(int i=0;i<s.length();i++) {
		ch=s.charAt(i);
		if(ch>='A'&&ch<='Z') {
			ch= (char)(ch+32);
		}
		s1+=ch;
	}

	System.out.println(s1);
}
}
