package HomeWork;

import java.util.Scanner;

public class ClassHomeWorkNo9 {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		System.out.println("enter the number");
		int y= sc.nextInt();
		int n=0, sum=0;
		while(y>0) {
			n=y%10;
			sum = sum +n;
			y/=10;
		}
		System.out.println(sum);
	}

}
