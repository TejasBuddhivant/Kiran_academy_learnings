package com.String.Homework;
/*write a program to check the stirng is angram or not 
e.g.

String s1="The Morse Code";
String s2="Here come dots";*/
public class QuestionNo13 {
public void angram(String s1,String s2) {
	String dups1=s1.toLowerCase().replaceAll(" ","");
	String dups2=s2.toLowerCase().replaceAll(" ","");
	int start=0, j=start+1;
	boolean isangram=false;
	
	for(int i=0;i<dups2.length();i++) {
		if(dups2.charAt(start)!=dups1.charAt(j)) {
			j++;
			isangram=false;
		}
		else {
			start++;
			isangram=true;
		}
	}
	if(isangram)
	System.out.println("It is angram");
	else
	System.out.println("It is not angram");
	
//	this is faliures but not useless 
//	int no=0;
//	int end= s1.length()-1;
//	boolean IsAngram=false;
//	for(int i=0;i<s1.length();i++) {
//		if(s1.charAt(no)!=s2.charAt(end)) {
//			IsAngram=false;
//			end--;
//			System.out.println(s1.charAt(end)+"//");
//		}
//		else {
//			IsAngram=true;
//			System.out.println(s1.charAt(no)+"*");
//			end=s1.length()-1;
//			no++;
//		}
//	}
//	if(IsAngram) {
//		System.out.println("It is angram");
//	}
//
//	else {
//		System.out.println("error");
//	}
}
}
