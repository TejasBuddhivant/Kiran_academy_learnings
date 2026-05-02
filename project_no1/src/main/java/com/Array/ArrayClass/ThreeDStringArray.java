package com.Array.ArrayClass;

import java.util.Scanner;

public class ThreeDStringArray {
	public void AcceptArray(int rows, int cols, int Dimension3, String arry[][][]) {
		Scanner sc = new Scanner(System.in);

		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				for (int k = 0; k < Dimension3; k++) {
					System.out.println("Element At dimension [" + i + "][" + j + "][" + k + "] :");
					arry[i][j][k] = sc.next();
				}
			}
			System.out.println("Now Enter Next :");
		}
		DisplayArray(rows, cols, Dimension3, arry);
	}

	public void DisplayArray(int rows, int cols, int Dimension3, String arr[][][]) {
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				for (int k = 0; k < Dimension3; k++) {
					System.out.print(arr[i][j][k] + " ");
				}
				System.out.println(".");
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {
		ThreeDStringArray a = new ThreeDStringArray();
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter how many Student Data you want to add : ");
		int rows= sc.nextInt();
		
		String arry[][][] = new String[rows][2][3];
		a.AcceptArray(rows, 1, 3, arry);

	}
}
