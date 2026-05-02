package com.Revison.ClassProbleam;

import java.util.Scanner;
public class Student {
private String SName;
private String SClass;
private int SRollNo;
private int SAge;
static int count=0;
static int indexNo=0;
static Student arr[]=new Student[5];
public Student() {
	AcceptStudtentData();
	AcceptProperties();
	ShowStudentArray(arr);
}
public Student(String Sname,String Sclass,int Sroll,int Sage) {
	setSName(Sname);
	setSClass(Sclass);
	setSRollNo(Sroll);
	setSAge(Sage);
	ShowProperties();
}

public void AcceptProperties() {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter student Name");
	setSName(sc.next());
	System.out.println("Enter Student Roll No");
	setSRollNo(sc.nextInt());
	System.out.println("Enter Student Class name");
	setSClass(sc.next());
System.out.println("ENter Student Age");	
setSAge(sc.nextInt());
}
public void ShowProperties() {
	System.out.println("Student INFORMATION");
	System.out.println("Student name	:"+getSName());
	System.out.println("Student Class	:"+getSClass());
	System.out.println("Student Rollno	:"+getSRollNo());
	System.out.println("Student Age	:"+getSAge());
}
public static void  AcceptStudentArray() {
	for(int i=0;i<arr.length;i++) {
		arr[i]=new Student();
		arr[i].AcceptProperties();
	}
}
public static void ShowStudentArray(Student arr[]) {
	for(int i=0;i<arr.length;i++) {
		arr[i].ShowProperties();
	}
}

public void AcceptStudtentData() {
	if(count<arr.length) {
		arr[count]=this;
		count++;
	}
	else {
		System.out.println("array is full");
	}
}
public void SortingArrayFromLtoH() {
	for(int i=0;i<arr.length;i++) {
		for(int j=i+1;j<arr.length;j++) {
			if(arr[i].getSAge()>arr[j].getSAge()) {
				Student j1= arr[i];
				arr[i]=arr[j];
				arr[j]=j1;
			}
		}
	}
	ShowStudentArray(arr);
	}

//3	 Search Student Record 
	public int FindStudent(int StudentNo) {
		for(int i=0;i<arr.length;i++) {
			if(arr[i].getSRollNo()==StudentNo) {
				indexNo = i;
				System.out.println("------------------------");
				System.out.println("--Student Record Found--");
				System.out.println("------------------------");
				arr[i].ShowProperties();
				System.out.println("------------------------");
				return 1;
			}
			else {
				System.err.println("----------------------------");
				System.err.println("- Student Record Not-Found -");
				System.err.println("----------------------------");
			return 0;
			}
			
		}
		return 0;
		
	}
public void DeleteData(int SRollNo) {
	if(FindStudent(SRollNo)==1) {
		
	}
}
public String getSName() {
	return SName;
}
public void setSName(String sName) {
	SName = sName;
}
public String getSClass() {
	return SClass;
}
public void setSClass(String sClass) {
	SClass = sClass;
}
public int getSRollNo() {
	return SRollNo;
}
public void setSRollNo(int sRollNo) {
	SRollNo = sRollNo;
}
public int getSAge() {
	return SAge;
}
public void setSAge(int sAge) {
	SAge = sAge;
}

}
