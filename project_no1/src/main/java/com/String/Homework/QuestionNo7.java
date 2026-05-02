package com.String.Homework;
/*7. write a program to remove all space from string 
e.g.
String s1="A man, a plan, a canal -- Panama";
output -: "Aman,aplan,acanal--Panama";*/
public class QuestionNo7 {
public void RemoveSpaces(String s) {
	String s1="";
	for(int i=0;i<s.length();i++) {
		if(s.charAt(i)==' ') {
			continue;
		}
		else {
			s1+=s.charAt(i);
		}
	}
	System.out.println(s1);
}
}
