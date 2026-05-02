package ClassRoomProbleams;

import java.util.Scanner;

public class QuestionNo5 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		System.out.println("ENTER THE NUMBER");
		int no1= sc.nextInt();
		int count=0;
		for(int k=1;k<=no1;k++) {
			if(no1%k==0) {
				count++;
			}
		}
		if(count==2) {
			System.out.println("The number is Prime");
		}
		else {
			System.out.println("The number is not Prime");
			
		}
	}
}
