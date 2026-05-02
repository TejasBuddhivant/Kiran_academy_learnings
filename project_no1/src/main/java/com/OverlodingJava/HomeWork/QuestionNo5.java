package com.OverlodingJava.HomeWork;

public class QuestionNo5 {
	public void DiffPara(String a, int b) {
		System.out.println("My Name is	:"+a);
		System.out.println("My Age is	:"+b);
	}
	public void DiffPara(int a, String b) {
		System.out.println("My Lucky Number is	:"+a);
		System.out.println("I am Male	:"+b);
	}
	public static void main(String[] args) {
		QuestionNo5 sc= new QuestionNo5();
		sc.DiffPara("Tejas", 21);
		System.out.println();
		sc.DiffPara(7, "Yes");
}
}
