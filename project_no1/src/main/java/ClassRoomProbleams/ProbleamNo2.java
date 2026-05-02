package ClassRoomProbleams;

import java.util.Scanner;

public class ProbleamNo2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter the value");
		int y= sc.nextInt();
		
		int n=0;
		int count=0;
		while(y>0) {
			n=y%10;
			y/=10;
			count++;
		}
		System.out.println(count);
	}
}
