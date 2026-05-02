package com.Array.ArrayClass;

import java.util.Scanner;

public class PracticeArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[][][][]=new int[4][4][4][2];
		Scanner sc= new Scanner(System.in);
		
		for(int i=0;i<4;i++) {
			for(int j=0;j<4;j++) {
				for(int k=0;k<4;k++) {
					for(int l=0;l<2;l++) {
						System.out.print("Enter element in 4 d: at index of["+i+"]["+j+"]["+k+"]["+l+"] :");
						arr[i][j][k][l]=sc.nextInt();
					}
					System.out.println("--");
				}
				
			}
		
		}
		
	
	
//	-------------------------------------
	for(int i=0;i<4;i++) {
		for(int j=0;j<4;j++) {
			for(int k=0;k<4;k++) {
				for(int l=0;l<2;l++) {
					System.out.print(" "+arr[i][j][k][l]);
				}
				System.out.println("--");
			}
			System.out.println("**");
		}
		System.out.println("()()");
	}
	System.out.println("++");
}

}
