package HomeWork;

import java.util.Scanner;

public class ClassHomeworkNo8 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int y= sc.nextInt();
		int n= 0;
		while(y>0) {
			n=y%10;
			if(n%2!=0) {
				System.out.println(n);
			}
			y/=10;
		}
	}
}
