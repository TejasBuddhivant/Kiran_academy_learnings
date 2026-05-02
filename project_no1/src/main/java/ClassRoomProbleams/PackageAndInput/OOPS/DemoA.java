package ClassRoomProbleams.PackageAndInput.OOPS;

import java.util.Scanner;

public class DemoA {
public static void main(String[] args) {
	A a= new A();
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter number to check a digit of number");
	int num1=sc.nextInt();
	System.out.println("Enter number for power");
	int num2=sc.nextInt();
	System.out.println(a.CountOfDigit(num1));
	System.out.println(a.PowerOfNumber(num2));
	
}
}
