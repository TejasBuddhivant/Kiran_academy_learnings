package com.MethodsInJAVA.HomeWork;

public class EmployeeDetails {
int Eid;
String EName;
String EDesignation;
double ESalary;
public void AcceptDetails(int a,String ename,String edesignation,double esal) {
	Eid=a;
	EName=ename;
	EDesignation = edesignation;
	ESalary= esal;

}
public void ShowDetails() {
	System.out.println("------ EMPLOYEE DETAILS ------");
	System.out.println("Employee Id :"+Eid);
	System.out.println("Employee Name :"+EName);
	System.out.println("Employee Designation :"+EDesignation);
	System.out.println("Employee Salary :"+ESalary);
}
}
