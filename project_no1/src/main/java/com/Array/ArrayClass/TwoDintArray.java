package com.Array.ArrayClass;

import java.util.Scanner;

public class TwoDintArray {
public static void main(String[] args) {
	int arr1[][]= new int[3][3];
	int arr2[][]= new int[3][3];
	TwoDintArray a= new TwoDintArray();
	a.AcceptArray(arr1);
	
	a.AdditionOfArray(arr1, arr2);
	
	
}
public void AcceptArray(int arr[][]) {
	for(int i=0;i<arr.length;i++) {
		for(int j=0;j<arr.length;j++) {
			System.out.print("Enter Array element at ["+i+"]["+j+"] :");
			Scanner sc = new Scanner(System.in);
			arr[i][j]= sc.nextInt();
		}
	}
}
public void ShowArray(int arr[][]) {
	for(int i=0;i<arr.length;i++) {
		for(int j=0;j<arr.length;j++) {
			System.out.print("["+arr[i][j]+"]");
			
		}
	}
}
public void AdditionOfArray(int arr[][], int arr2[][]) {
	int arr3[][]=new int [arr.length][arr.length];
	for(int i=0;i<arr.length;i++) {
		for(int j=0;j<arr2.length;j++) {
			arr3[i][j]= arr[i][j]+arr2[i][j];
		}
	}
	ShowArray(arr3);
}
public void SubtractionOfArray(int arr[][], int arr2[][]) {
	int arr3[][]=new int [arr.length][arr.length];
	for(int i=0;i<arr.length;i++) {
		for(int j=0;j<arr2.length;j++) {
			arr3[i][j]= arr[i][j]-arr2[i][j];
		}
	}
	ShowArray(arr3);
}
}
