package ClassRoomProbleams;

import java.util.Scanner;
//reverse the number
public class QuestionNo4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("ENTER THE NUMBER :");
		int y= sc.nextInt();
		int n=0;
		int rev=0;
		int no2=y;
		while(y>0) {
			n=y%10;
			y/=10;
			rev=(rev*10)+n;
		}
		if(rev==no2) {
			System.out.println(no2+" its the paliendrom");
		}
		else {
			System.out.println(no2+" its not paliendrom");
		}
	}
}
