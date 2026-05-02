package HomeWork;

import java.util.Scanner;

public class ClassHomeWorkNo4 {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		//this is the program to show number each at one time
		System.out.println("enter a number");
		int y= sc.nextInt();
		int n=0;
		while(y>0) {
//			System.out.println(y);
			n=y%10;
			System.out.println(n);
		
			y/=10;
		}
	}
}
