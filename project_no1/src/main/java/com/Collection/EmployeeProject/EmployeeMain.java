package com.Collection.EmployeeProject;

public class EmployeeMain {
public static void main(String[] args) {
	Employee E= new Employee();
	E.AcceptDetails();
	System.out.println("-----Employee Details------");
	E.ShowArrayByItr();
	System.out.println("-----Tester's list--------");
	E.ShowSpecificRecord("tester");
	System.out.println("-----Devloper's list-------");
	E.ShowSpecificRecord("devloper");
}
}
