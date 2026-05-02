package ClassRoomProbleams.PatternProbleams.Homework;

import java.util.Scanner;

public class TwinPrimeNumber {
	public boolean IsPrime(int num) {
		boolean isPrime= true;
		if(num<=1) {
			
			isPrime=false;
		}else {
		for(int i=2;i<=num/2;i++) {
			if(num %i ==0) {
				isPrime= false;
				break;
			}

		}
		}
		return isPrime;
	}
public static void main(String[] args) {
//	4. write a program to check the numbers are twins prime number 
//	e.g.
//	int n1=5,int n2=3
//		- difference between both prime number is 1 
	TwinPrimeNumber a= new TwinPrimeNumber();
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter First number :");
int num1=sc.nextInt();
System.out.println("Enter Second number :");
int num2=sc.nextInt();
int count = 0;

if(a.IsPrime(num1) && a.IsPrime(num2)) {
	if(num1>num2) {
		for(int i=num2;i<num1;i++)
		{
			count++;
		}
		
	}
	else if(num2>num1) {
		for(int i=num1;i<num2;i++) {
			count++;
			
		}
	}
}
else {
	System.out.println("Entered Numbers are not prime ");
}

if(a.IsPrime(count)) {
	System.out.println("Number is Twin Prime : "+count);
}
else {
	System.out.println("Number is Not Twin Prmie : "+count);
}
}
}
