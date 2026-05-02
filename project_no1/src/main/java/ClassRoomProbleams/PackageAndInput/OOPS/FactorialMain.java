package ClassRoomProbleams.PackageAndInput.OOPS;

import java.util.Scanner;

public class FactorialMain {
public static void main(String[] args) {
	Factorial a= new Factorial();
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter a number :");
	int num1= sc.nextInt();
	
	a.Factorial(num1);
}
}
