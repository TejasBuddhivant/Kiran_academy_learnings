package com.MethodsInJAVA.HomeWork;

import java.util.Scanner;

public class MyDetails {
int MyAge;
String MyName;
String MyQulify;
int total;
int Mmath;
int Msci;
int Meng;
int Mhis;
int Mdraw;

	public void AcceptDetails(int age, String Name ,String Qulif) {
		
		MyAge=age;
		MyName=Name;
		MyQulify=Qulif;		
	}
	public void AcceptMarks() {
		Scanner sc= new Scanner(System.in);
		System.out.println("---------------------------");
		System.out.println("----- NOW ENTER MARKS -----");
		System.out.println("---------------------------");
		System.out.println("Enter Math Marks");
		int math=sc.nextInt();
		System.out.println("Enter Science Marks");
		int sci =sc.nextInt();
		System.out.println("Enter English Marks");
		int eng= sc.nextInt();
		System.out.println("Enter History Marks");
		int his = sc.nextInt();
		System.out.println("Enter Drwaing Marks");
		int draw = sc.nextInt();
	
		Mmath=math;
		Msci=sci;
		Meng=eng;
		Mhis=his;
		Mdraw=draw;
		total = math+sci+eng+his+draw;
		
	}
	public void Showdetails() {
		System.out.println("------- My Details --------");
		System.out.println("Name :"+MyName);
		System.out.println("Age  :"+MyAge);
		System.out.println("Qulification:"+MyQulify);
		System.out.println("---------------------------");
		System.out.println("-------   Marks  ----------");
		System.out.println("---------------------------");
		System.out.println("ENGLISH 	:"+Meng);
		System.out.println("SCIENCE     :"+Msci);
		System.out.println("MATHAMATICS :"+Mmath);
		System.out.println("HISTORY     :"+Mhis);
		System.out.println("DRAWING     :"+Mdraw);
		System.out.println("TOTAL       :"+total);
		if(total>=80) {
			System.out.println("YOUR ARE PASSED WITH A GRADE");
		}
		else if(total>=55 && total<=80) {
			System.out.println("YOUR ARE PASSED WITH B GRADE");
		}
		else if(total>=40 && total <=55) {
			System.out.println("YOUR ARE PASSED WITH C GRADE");
		}
		else if(total>=35 && total <=40) {
			System.out.println("YOUR ARE PASSED WITH D GRADE");
		}
		else {
			System.out.println("YOUR FAILD");
		}
		
	}
}
