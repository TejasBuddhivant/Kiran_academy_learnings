package ClassRoomProbleams.PackageAndInput.OOPS;

import java.util.Scanner;

public class Special_number_main {
public static void main(String[] args) {
	Special_Number a= new Special_Number();
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter a number :");
	int num1=sc.nextInt();
	a.SpecialNumber(num1);
	
}
}
