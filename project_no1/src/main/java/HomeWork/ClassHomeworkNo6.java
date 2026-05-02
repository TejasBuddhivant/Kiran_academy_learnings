package HomeWork;

import java.util.Scanner;

public class ClassHomeworkNo6 {

	public static void main(String[] args) {
		Scanner s =new Scanner(System.in);
		
		System.out.println("enter the number");
		int y= s.nextInt();
		int n=0;
		while(y>0) {
			n=y%10;
			System.out.println(n*n);
			y/=10;
		}
	}
}
