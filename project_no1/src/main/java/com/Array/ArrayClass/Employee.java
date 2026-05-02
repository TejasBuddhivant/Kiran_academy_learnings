package com.Array.ArrayClass;

import java.util.Scanner;

public class Employee {
private int EmployeeAge;
private String EmployeeName;
private double EmployeeSal;
private static Employee employee[]= new Employee[3];
Scanner sc = new Scanner(System.in);
public Employee() {
	
}
public Employee(int Eage,String Ename,double Esal) {
	setEmployeeAge(Eage);
	setEmployeeName(Ename);
	setEmployeeSal(Esal);

}
public void AcceptEmployee() {
	System.out.println("Enter Name of employee :");
	String Ename=sc.next();
	System.out.println("enter Age of Employee");
	int Eage= sc.nextInt();
	System.out.println("enter salary of employee");
	double Esal= sc.nextDouble();
	setEmployeeAge(Eage);
	setEmployeeName(Ename);
	setEmployeeSal(Esal);
}
public int getEmployeeAge() {
	return EmployeeAge;
}
public void setEmployeeAge(int employeeAge) {
	EmployeeAge = employeeAge;
}
public String getEmployeeName() {
	return EmployeeName;
}
public void setEmployeeName(String employeeName) {
	EmployeeName = employeeName;
}
public double getEmployeeSal() {
	return EmployeeSal;
}
public void setEmployeeSal(double employeeSal) {
	EmployeeSal = employeeSal;
}
public static Employee[] getEmployee() {
	return employee;
}


public void AcceptEmployeeArray() {
	for(int i=0;i<employee.length;i++) {
		employee[i]=new Employee();
		employee[i].AcceptEmployee();
	}
	
}
public void ShowEmployeeArray() {
	SortByAge();
	for(int i=0;i<employee.length;i++) {
		employee[i].ShowProperties();
	}
	System.out.println();
}

public void ShowProperties() {
	System.out.println("Employee Age	:"+getEmployeeAge());
	System.out.println("Employee Name	:"+getEmployeeName());
	System.out.println("Employee Salary	:"+getEmployeeSal());
}
public static void SortByAge() {
	for(int i=0;i<employee.length;i++) {
		for(int j=i+1;j<employee.length;j++) {
			if(employee[i].getEmployeeAge()>=employee[j].getEmployeeAge()) {
				Employee em= employee[i];
				employee[i]=employee[j];
				employee[j]=em;
			}
		}
	}
}
}
