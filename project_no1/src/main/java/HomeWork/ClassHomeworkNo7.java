package HomeWork;

import java.util.Scanner;

public class ClassHomeworkNo7 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the no :");
		int y= sc.nextInt();
		int n=0;
		while(y>0) {
			n=y%10;
			y/=10;
//			if(n%2==0) {
//				System.out.println(n);
//			}
			
			if(y%2==0) {
				System.out.println(n);
			}
		}
	}
}
