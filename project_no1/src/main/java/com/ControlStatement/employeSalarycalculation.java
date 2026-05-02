package com.ControlStatement;

import java.util.Scanner;

public class employeSalarycalculation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER EMPLOYEE name , salary, post");
		String EName = sc.next();
		double Esalary = sc.nextDouble();
		String Epost = sc.next();
		
//		double da = 0.05 *Esalary;
//		double inhand = Esalary -da;
		
		double da= (Esalary*5)/100;
		double hra =(Esalary*15)/100;
		double tra = (Esalary* 5)/100;
		double pt = (Esalary *10)/100;
		double pf = (Esalary *12)/100;
		
		
		
		double total= da+hra+tra+pt+pf;
		
		System.err.println("total salary is :"+total);
		
		
	}

}
