package HomeWork.ClassANDMethods;

import java.util.Scanner;

public class Employee {
	Scanner sc = new Scanner(System.in);
	int Eid;
	String EName;
	double Esalary;
	String Epost;
	double da;
	double hra;
	double tra;
	double pt;
	double pf;
	public void Edetails() {
	System.out.println("ENTER EMPLOYEE id , name , salary, post");
	Eid=sc.nextInt();
	EName = sc.next();
	Esalary = sc.nextDouble();
	Epost = sc.next();
	}
	
public double DA() {
	da= (Esalary*5)/100;
	 System.out.println("EMPLOYEE DA IS :"+da);
	return da;
}
	
public double HRA() {
	 hra =(Esalary*10)/100;
	 System.out.println("EMPLOYEE HRA IS :"+hra);
	return hra;
}
public double TRA() {
	 tra = (Esalary* 15)/100;
	 System.out.println("EMPLOYEE TRA IS :"+tra);
	return tra;
}
public double PT() {
	 pt = (Esalary *10)/100;
	 System.out.println("EMPLOYEE PT IS :"+pt);
	return pt;
}
public double PF() {
	 pf = (Esalary *12)/100;
	 System.out.println("EMPLOYEE PF IS :"+pf);
	return pf;
}
	
	double gross_salary;
	public void GrosSalary() {
		gross_salary=Esalary+da+hra+tra;
		System.out.println("The GROSS SALARY IS : "+gross_salary);
	}
    public void NetSalary() {
    	double net_salary=gross_salary-(pt+pf);
    	System.out.println("The NET SALARY IS : "+net_salary);
    }
	
	
	
}
