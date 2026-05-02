package com.OverlodingJava.HomeWork;

public class QuestionNo3 {
public void DiffPara(String a, int b) {
	System.out.println("My Name is	:"+a);
	System.out.println("My Age is	:"+b);
}
public void DiffPara(int a, boolean b) {
	System.out.println("My Lucky Number is	:"+a);
	System.out.println("I am Male	:"+b);
}
public static void main(String[] args) {
	QuestionNo3 sc= new QuestionNo3();
	sc.DiffPara("Tejas", 21);
	System.out.println();
	sc.DiffPara(7, true);
}
}
