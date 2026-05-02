package com.Array.ArrayClass;

import java.util.Scanner;

public class AcceptArray {

	public static void main(String[] args) {
//		int y[]= new int[5];
//		String y[]= new String[5];
		char y[]= new char[5];
//		double y[]= new double[5];
		int a= 100;
		AcceptArray a1= new AcceptArray();
		a1.AcceptArray(y);
		a1.showArray(y);
	}
//	public void showArray(double a[]) {
//		public void showArray(String a[]) {
//			public void showArray(int a[]) {
				public void showArray(char a[]) {

		System.out.println();
		System.out.println("Value from array -: ");
		for(int k=0;k<a.length;k++) {
			System.out.println(a[k]+" ");
		}
	}
//	public void AcceptArray(int y[]) {
//	public void AcceptArray(String y[]) {
	public void AcceptArray(char y[]) {
//		public void AcceptArray(double y[]) {
//		int len=y.length;
//		String len=y.length;
		int len=y.length;
//		double len=y.length;
		System.out.println("Length :"+len);
		System.out.println();
		Scanner sc= new Scanner(System.in);
		for(int k=0;k<len;k++) {
			System.out.println("Enter number in array of index :"+k);
//			y[k]=sc.nextInt();
//			y[k]=sc.next();
//			y[k]=sc.nextDouble();
			y[k]=sc.next().charAt(0);


		}
	}
}
