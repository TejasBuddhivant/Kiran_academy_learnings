package ClassRoomProbleams;

import java.util.Scanner;

public class QuestionNo6 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("ENter the number");
		int y= sc.nextInt();
		int fact=1;
		for(int k=1;k<=y;k++) {
			fact=fact*k;
		}
		System.out.println(fact);
	}
}
