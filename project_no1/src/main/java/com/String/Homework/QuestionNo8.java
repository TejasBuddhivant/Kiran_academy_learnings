package com.String.Homework;

/*8. write a program to remove all special symbols and space from string 
e.g.
String s1="A man, a plan, a canal -- Panama";
output -: "AmanaplanacanalPanama";
pu*/
public class QuestionNo8 {
	public void RemoveSpecialSym(String s) {
		String s1 = "";

		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if((ch>='a'&& ch<='z')||(ch>='A'&&ch<='Z')) {
				s1+=s.charAt(i);
			}
			else {
				continue;
			}
		}
		System.out.println(s1);
	}
}
