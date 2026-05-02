package ClassRoomProbleams.PatternProbleams.Homework;

import java.util.Scanner;

public class SumofNumberMain {
public static void main(String[] args) {
	SumOfnumber a= new SumOfnumber();
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter a range of number");
	int num1 = sc.nextInt();
	System.out.println("Enter a second number");
	int num2= sc.nextInt();
	System.out.println(a.sum(num1)+" : "+a.sum(num2));
}
}
