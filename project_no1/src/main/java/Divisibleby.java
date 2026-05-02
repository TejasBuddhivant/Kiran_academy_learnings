import java.util.Scanner;


public class Divisibleby {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int no = sc.nextInt();
		if(no%3==0 && no%5==0)
			System.out.println("the number is divisible");
		else
			System.out.println("the number is not divisible");
	}

}
