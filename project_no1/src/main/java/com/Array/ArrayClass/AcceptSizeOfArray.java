package com.Array.ArrayClass;

import java.lang.reflect.Array;
import java.util.Scanner;

public class AcceptSizeOfArray {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter Array Size");
	
	int a1[] =new int[sc.nextInt()];
	
	for(int k=0; k<a1.length;k++) {
		System.out.println("Enter value for array of index number :"+k);
		a1[k]= sc.nextInt();
	}
	
	for(int k=0;k<a1.length;k++) {
		System.out.print(a1[k]+" ");
	}
}
}
