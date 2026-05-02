package ClassRoomProbleams.PackageAndInput.OOPS;

import java.util.Scanner;

public class NetFlexMain {

public static void main(String[] args) {
	Netflix s= new Netflix();
	NetFlexMain o=new NetFlexMain();
	Scanner sc= new Scanner(System.in);
	System.out.println("Welcome To Netflex ");
	System.out.println("ENTER YOUR INFO UNDER");
	System.out.println("Enter Name");
	String uname= sc.next();
	System.out.println("Enter Mobile Number");
	long umob= sc.nextLong();
	System.out.println("Enter id");
	int uid=sc.nextInt();
	System.out.println("Enter Password");
	String upass= sc.next();
	s.SetUserProperties(uid, upass, uname, umob);
	s.ShowUserDetails(s);

}
}
