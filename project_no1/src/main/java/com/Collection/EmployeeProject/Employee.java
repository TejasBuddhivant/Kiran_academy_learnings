package com.Collection.EmployeeProject;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Employee {
private int emp_id;
private String emp_name;
private String emp_role;
private double emp_Sal;
public Scanner sc=new Scanner(System.in);
public ArrayList<Employee> list= new ArrayList<Employee>();



public void ShowSpecificRecord(String role) {
	for(Employee t: list) {
		if(t.getEmp_role().equals(role)) {
			t.ShowData();
		}
	}
}

//-------------------To find the particular Record----------------
public void FindRecord(String Role) {
	for(Employee e: list) {
		if(e.getEmp_role().equals(Role)) {
			System.out.println("Record Found");
			e.ShowData();
		}
		else {
			System.out.println("Record Not Found");
		}
	}
}

//---------------------------Accept the employee records------------
public void AcceptEmployeRec() {
	System.out.print("enter Name");
	setEmp_name(sc.nextLine());
	System.out.println("Enter Id");
	setEmp_id(sc.nextInt());
	System.out.println("Enter role of employee");
	setEmp_role(sc.next());
	System.out.println("enter Salary of employee");
	setEmp_Sal(sc.nextDouble());
	System.out.println("employee record has inseted successfuly");
}

//--------------------Show the Data -------------------------
public void ShowData() {
	System.out.println("-----------------------------");
	System.out.println("Employee Id :"+this.getEmp_id());
	System.out.println("Employee Name :"+this.getEmp_name());
	System.out.println("Employee Role :"+this.getEmp_role());
	System.out.println("Employee Salary :"+this.getEmp_Sal());
	System.out.println("-----------------------------");
	System.out.println();
}
//-------------------Show the recordes in arraylist------------

public void ShowArrayByItr() {
		System.out.println("Iterator interface ");
		Iterator<Employee> it= list.iterator();
		while(it.hasNext()) {
			Employee o=it.next();
			o.ShowData();
		}
		
	}

//-------------------inserting the recordes in arraylist------------
public void AcceptDetails() {
System.out.println();

	for(int i=0;i<5;i++) {
		Employee o=new Employee();
		o.AcceptEmployeRec();
	list.add(o);
	}
}


//-------Employee getters and setters----------
public int getEmp_id() {
	return emp_id;
}
public void setEmp_id(int emp_id) {
	this.emp_id = emp_id;
}
public String getEmp_name() {
	return emp_name;
}
public void setEmp_name(String emp_name) {
	this.emp_name = emp_name;
}
public String getEmp_role() {
	return emp_role;
}
public void setEmp_role(String emp_role) {
	this.emp_role = emp_role;
}
public double getEmp_Sal() {
	return emp_Sal;
}
public void setEmp_Sal(double emp_Sal) {
	this.emp_Sal = emp_Sal;
}

@Override
public String toString() {
	return "Employee [emp_id=" + emp_id + ", emp_name=" + emp_name + ", emp_role=" + emp_role + ", emp_Sal=" + emp_Sal
			+ "]";
}


}
