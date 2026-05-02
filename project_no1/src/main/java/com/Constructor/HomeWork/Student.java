package com.Constructor.HomeWork;

import java.rmi.StubNotFoundException;

public class Student {
private int  studentId;
private String studentName;
private char grade;

public void setStudentId(int Sid) {
	studentId=Sid;
}
public int getStudentId() {
	return studentId;
}
public void setStudentName(String Name) {
	studentName= Name;
}
public String getStudentName() {
	return studentName;
}
public void setGrade(char a) {
	grade = a;
}
public char getGrade() {
	return grade;
}
public Student () {
	setStudentName("unkonwn");
	setStudentId(0);
	setGrade('c');
}
public Student(int Sid, String Sname,char Sgrade) {
	setStudentName(Sname);
	setStudentId(Sid);
	setGrade(Sgrade);
}
public void ShowDetails() {
	System.out.println("Student Info");
	System.out.println("Student ID	:"+getStudentId());
	System.out.println("Student Name	:"+getStudentName());
	System.out.println("Student Grade   :"+getGrade());
}
}
