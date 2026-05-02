package com.Array.ArrayClass;

import java.util.Scanner;

public class StringArray {
public static void main(String[] args) {
	String arr[]= new String[3];
	Scanner sc= new Scanner(System.in);
	for(int i=0;i<arr.length;i++) {
		arr[i]=sc.next();
	}
	
	for(int j=0;j<arr.length;j++) {
		System.out.print(arr[j]+" ");
	}
}
}
