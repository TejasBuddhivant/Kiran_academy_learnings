package ClassRoomProbleams.PatternProbleams.Homework;

import java.util.Scanner;

public class PatternEachNumber {
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter a number to print pattern :");
	
	int num=sc.nextInt();
	int rev=0;
	int temp=0;
	while(num>0) {
		int n=num%10;
		rev= (rev*10)+n;
		num/=10;
	}
	
	while(rev>0) {
		int n=rev%10;
		for(int i=0;i<n;i++) {
			System.out.print(n);
		}
		System.out.println();
		
		rev/=10;
	}
}
}
