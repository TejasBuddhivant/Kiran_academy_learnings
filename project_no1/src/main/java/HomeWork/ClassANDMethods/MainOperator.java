package HomeWork.ClassANDMethods;

import java.util.Scanner;

public class MainOperator {
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	MathOperation a= new MathOperation();
	
	System.out.println("Enter Num 1:");
	int num1=sc.nextInt();
	System.out.println("Enter Num2:");
	int num2=sc.nextInt();
	
	System.out.println("NOW CHOOSE THE OPERATION YOU WANT TO DO ON THE NUMBERS : ");
	System.out.println("1. Enter One for Addition.");
	System.out.println("2. Enter Two for Subtraction.");
	System.out.println("3. Enter Three for Multiplication.");
	System.out.println("4. Enter Four for Division.");
	System.out.println("5. Enter Five for Modulus.");
	System.out.println("NOW ENTER THE NUMBER.");
	int Oprationnum= sc.nextInt();
	switch (Oprationnum) {
	case 1: {
		System.out.println("The Addition of two number is : "+a.Addition(num1, num2));
		break;
	}
	case 2: {
		System.out.println("The Subtraction of two number is : "+a.Subtraction(num1, num2));
		break;
	}
	
	case 3: {
		System.out.println("The Multiplication of two number is : "+a.Multiplication(num1, num2));
		break;
	}
	case 4: {
		System.out.println("The Division of two number is : "+a.Division(num1, num2));
		break;
	}
	case 5: {
		System.out.println("The Modulus of two number is : "+a.Modulus(num1, num2));
		break;
	}
	default:
		System.err.println("Unexpected value: " + Oprationnum);
	}
}
}
