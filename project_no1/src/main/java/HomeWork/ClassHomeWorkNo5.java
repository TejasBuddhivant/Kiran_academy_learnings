package HomeWork;

import java.util.Scanner;

public class ClassHomeWorkNo5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number :");
		int y= sc.nextInt();
		int n=0;
		//this the program to show the cube of the each no you entered

		
		while(y>0) {
			n=y%10;
			System.out.println(n+" the cube of the number is :"+n*n*n);
			y= y/10;
		}
		
	}
}
