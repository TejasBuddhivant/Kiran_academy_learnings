package com.String.Homework;

import java.util.Scanner;

public class CountChar {
public int CharCount(String s) {
	int count=0;
	for(int i=0;i<s.length();i++) {
		count++;
	}
	return count;
}
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter word");
	String s=sc.nextLine();
	CountChar c= new CountChar();
    System.out.println(c.CharCount(s));
}
}
