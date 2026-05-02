import java.util.Scanner;

public class EmployeeInfo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc= new Scanner(System.in);
System.out.println("ENTER EMPLOYEE name , salary ,id , post");
String EName = sc.next();
double Esalary = sc.nextDouble();
int Eid = sc.nextInt();
String Epost = sc.next();

System.out.println("YOU ENTERED VALUE IS \n"+"Employee Name   :"+EName+"\nEmployee ID     :"+Eid+"\nEmployee Post   :"+Epost+"\nEmployee Salary :"+Esalary);
	}

}
