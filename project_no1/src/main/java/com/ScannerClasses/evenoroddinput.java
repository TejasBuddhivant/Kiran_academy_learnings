package com.ScannerClasses;

import java.util.Scanner;

public class evenoroddinput {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the integer number to check the value is even or odd");
		int no = sc.nextInt();
		if (no%2==0)
			System.out.println("Number is even");
		else 
			System.out.println("Number is odd");
	}

}
