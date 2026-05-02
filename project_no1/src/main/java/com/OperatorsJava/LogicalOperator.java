package com.OperatorsJava;

public class LogicalOperator {

	public static void main(String[] args) {
		int a=10, b= 20;
//		for and &&
		System.out.println(a>b && a<b); //false true = false
		System.out.println(a<=b && a>=b);//true false = false
		System.out.println(a<b && a<=b); //true true = true
		System.out.println(a==b && a==b); //false false = false
		
		
//		for logical OR ||
		System.out.println();
		System.out.println();
		System.out.println(a>b || a<b); //false true = true
		System.out.println(a<=b || a>=b);//true false = true
		System.out.println(a<b || a<=b); //true true = true
		System.out.println(a==b || a==b); //false false = false
		
		
//		for logical NOT !
		System.out.println();
		System.out.println();
		System.out.println(a>b || !(a<b)); //false false = false
		System.out.println(a<=b || !(a>=b));//true true = true
		System.out.println(a<b || !(a<=b)); //true false = true
		System.out.println(a==b || !(a==b)); //false true = true
		
	}

}
