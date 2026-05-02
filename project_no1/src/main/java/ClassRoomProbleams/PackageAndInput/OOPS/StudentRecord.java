package ClassRoomProbleams.PackageAndInput.OOPS;

import java.util.Scanner;

public class StudentRecord {
public static void main(String[] args) {
	StudentProperties Student= new StudentProperties();
	Scanner sc= new Scanner(System.in);
	
	System.out.println("Enter Student Record");
	
	System.out.println("Enter ID:");
	int Sid=sc.nextInt();
	System.out.println("Enter Student Name:");
	String sName=sc.next();
	System.out.println("Enter Student Class:");
	String sClass=sc.next();
	System.out.println("Enter Student Marks:");
	int sMarks= sc.nextInt();
	Student.setStudentProp(Sid, sName, sClass, sMarks);
	
	System.out.println("----------------------");
	System.out.println("----------------------");
	System.out.println("Student Id"+Student.getStudentId());
	System.out.println("Student Record");
	System.out.println("Student Id"+Student.getStudentId());
	System.out.println("Student Id"+Student.getStudentName());
	System.out.println("Student Id"+Student.getStudentClass());
	System.out.println("Student Id"+Student.getStudentMarks());
}
}
