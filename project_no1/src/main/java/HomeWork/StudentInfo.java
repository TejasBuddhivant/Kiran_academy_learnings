package HomeWork;

import java.util.Scanner;

public class StudentInfo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc = new Scanner(System.in);

System.out.println("Enter the student name, age , city");
String Name= sc.next();
int age =sc.nextInt();
String City= sc.next();

System.out.println("Your Entered value is \n"+"Name :"+Name+"\nAge  :"+age+"\nCity :"+City);
	}

}
