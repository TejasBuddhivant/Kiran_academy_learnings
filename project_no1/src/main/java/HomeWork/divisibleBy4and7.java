package HomeWork;

import java.util.Scanner;

public class divisibleBy4and7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc =new Scanner(System.in);
		
		System.out.println("enter the range ");
		int first = sc.nextInt();
		System.out.println("to");
		int last = sc.nextInt();
		
		for(int k=first;k<=last;k++){
			if(k%4==0 && k%7==0) {
				System.out.println(k);
			}
		}
		
		
	}

}
