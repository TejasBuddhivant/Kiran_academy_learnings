package com.String.Homework;
/*11. write a program to convert string into sentence case 
e.g.
String s1="the sky is blue and the roses are red";
output -: "The Sky Is Blue And The Roses Are Red";*/
public class QuestionNo11 {
public void SentenseCase(String s) {
	String s1="";
	char ch=' ';
    boolean firstChar=true;
    for(int i=0;i<s.length();i++) {
    	ch=s.charAt(i);
    	if(ch>='a'&&ch<='z'&& firstChar) {
    		ch=(char)(ch-32);
    		firstChar= false;
    	}
    	else if(ch==' ') {
    		firstChar = true;
    	}
    	s1+=ch;
    }
System.out.println(s1);

}
}
