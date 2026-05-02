package ClassRoomProbleams;

import java.util.Scanner;

public class QuestionNo7 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter  the base and then power");
		int base= sc.nextInt();
		int pow= sc.nextInt();
		int result= 1;
		for(int k=1;k<=pow;k++) {
			result *=base;
		}
		System.out.println(result);
	}
}
