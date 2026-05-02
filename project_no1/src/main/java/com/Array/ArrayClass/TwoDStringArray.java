package com.Array.ArrayClass;

import java.util.Scanner;

public class TwoDStringArray {
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	String arr[][]= new String[2][2];
	
	for(int i=0;i<2;i++) {
		for(int j=0;j<2;j++) {
			System.out.print("Enter element of ["+i+"]["+j+"] :");
			arr[i][j]=sc.next();
		}
	}
	
	System.out.println("---------------------");
	for(int i=0;i<2;i++) {
		for(int j=0;j<2;j++) {
			System.out.print(arr[i][j]+" ");
		}
		System.out.println(".");
	}
}
}
