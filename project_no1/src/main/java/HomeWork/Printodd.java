package HomeWork;

import java.util.Scanner;

public class Printodd {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter range from :");
	int first =sc.nextInt();
	System.out.println("to :");
	int last = sc.nextInt();
	
	for(int k=first;k<=last;k++) {
		if(k%2==1) {
			System.out.println(" the odd no are"+k);
		}
	}
	}

}
