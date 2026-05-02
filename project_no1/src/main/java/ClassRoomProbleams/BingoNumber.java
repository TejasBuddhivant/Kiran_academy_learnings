package ClassRoomProbleams;

import java.util.Scanner;

public class BingoNumber {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter number to find out it is bingo or not :");
		boolean a=false;
		int y=sc.nextInt();
		
		if(y%7==0) {
			System.out.println("its divisible by 7 "+y+"And");
			int n=1;
			while(y>0) {
				n=y%10;
				y=y/10;
			
				if(n==7) {
					a=false;
					break;
					
				}
				else
				{
					a=true;
					
				}
			}
			
		}
		else {
			System.out.println("Its not divisible by 7");
		}
		if(a==true) {
			System.out.println("its bingo "+a);
			
		}
		else { 
		System.out.println("Its not bingo "+a);
		}

}
}