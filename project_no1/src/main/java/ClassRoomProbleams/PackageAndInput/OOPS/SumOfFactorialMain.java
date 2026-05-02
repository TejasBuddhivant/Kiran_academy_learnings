package ClassRoomProbleams.PackageAndInput.OOPS;

import java.util.Scanner;

public class SumOfFactorialMain {
public static void main(String[] args) {
	SumOfFactorial a= new SumOfFactorial();
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter a number :");
	int num1= sc.nextInt();
	a.Sum_Of_Factorial(num1);
}
}
