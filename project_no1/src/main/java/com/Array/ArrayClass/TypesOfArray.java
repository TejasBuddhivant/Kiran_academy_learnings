package com.Array.ArrayClass;

import java.util.Scanner;

public class TypesOfArray {
	public static void main(String[] args) {
		
	Scanner sc= new Scanner(System.in);
// there are three types of array in java language 
	// 1 - One dimentional array
//	int a[]= new int[5];
//	System.out.println("Enter elements in array");
//	for(int i=0;i<a.length;i++) {
//		a[i]=sc.nextInt();
//	}
//	System.out.println("----------------------");
//	for(int j=0;j<a.length;j++) {
//		System.out.println(a[j]+" ");
//	}
//	System.out.println("----------------------");

	
	
	// 2 - Two dimentional array
//	System.out.println("enter how many rows you want in 2d array");
//	int row= sc.nextInt();
//	System.out.println("enter how many coloums you want in 2d array");
//	int col= sc.nextInt();
//	int b[][]= new int [row][col];
//	System.out.println("Enter array elements");
//	for(int i=0;i<row;i++) {
//		for(int j=0;j<col;j++) {
//			b[i][j]=sc.nextInt();
//		}
//	}
//	System.out.println("Which number you want to find out :");
//	int num= sc.nextInt();
//	System.out.println("-----------------------");
//	for(int i=0;i<row;i++) {
//		for(int j=0;j<col;j++)
//		{
//			if(b[i][j]==num) {
//			System.out.print("Element found at	:ROW NO["+i+"] : COL NO["+j+"]");
//			break;
//			}
//		}
//		
//	}
//	
//	System.out.println("\n-----------------------");
	
	
	// 3 - Multidimentional array
	int c[][][]= new int [2][2][3];
	
	for(int i=0;i<2;i++) {
		for(int j=0;j<2;j++) {
			for(int k=0;k<3;k++) {
				System.out.print("Enter element at [" + i + "][" + j + "][" + k + "]: ");
				c[i][j][k]=sc.nextInt();
			}

		}
	}
	System.out.println("-----------------");
	for(int i=0;i<2;i++) {
		for(int j=0;j<2;j++) {
			for(int k=0;k<3;k++) {
				System.out.print(c[i][j][k]+" ");
			}
		System.out.print(" | ");
		}
		System.out.println();
	}
	
	}
}
