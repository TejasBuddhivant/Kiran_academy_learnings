package com.MethodsInJAVA.HomeWork;

public class StudentProp {
	int Sage;
	String sname;
public void acceptSrecord(String Sname,int age) {
	sname=Sname;
	Sage=age;
}
public void ShowRecord() {
	System.out.println("Name of student is :"+sname);
	System.out.println("Age of student is :"+Sage);
}
}
