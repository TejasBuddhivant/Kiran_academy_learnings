package com.MethodsInJAVA.ClassRoomProbleam;

import java.util.Scanner;

public class FactorailMain {
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	Factorial a = new Factorial();
int num = sc.nextInt();
int result= a.Fact(num);
	System.out.println(result);
}
}
