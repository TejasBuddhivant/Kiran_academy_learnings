package ClassRoomProbleams;

import java.util.Scanner;

public class QuestionNo3 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int y= sc.nextInt();
		int n=0, count=0;
		while(y>0) {
			n=y%10;
			
			y=y/10;
			//System.out.print(n);
			count=(count*10)+n;
			
		}
		System.out.println(count);
	}
}
