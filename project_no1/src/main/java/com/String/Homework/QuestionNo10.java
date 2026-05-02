package com.String.Homework;

/*write a program to convert string into upper case (not used inbuilt method)
e.g.
String s1="A man, a plan, a canal -- Panama";
output -: "A MAN, A PLAN, A CANAL -- PANAMA";*/
public class QuestionNo10 {
public void ToUpperCase(String s) {
	String s1="";
	char ch=' ';
	for(int i=0;i<s.length();i++) {
		ch=s.charAt(i);
		if(ch>='a'&&ch<='z') {
			ch= (char)(ch-32);
		}
		s1+=ch;
	}
	System.out.println(s1);
}
}
