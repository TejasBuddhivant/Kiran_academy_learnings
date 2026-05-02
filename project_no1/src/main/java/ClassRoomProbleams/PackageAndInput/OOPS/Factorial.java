package ClassRoomProbleams.PackageAndInput.OOPS;

public class Factorial {
public void Factorial(int n) {
	int fact=0;
	while(n>0) {
		int num=n%10;
		 int nu = 1, k = 1;   // factorial must start from 1
		    while (k <= num) {
		        nu *= k;
		        k++;
		        System.out.print(nu+" ");
		    }
		    System.out.println();
		    n/=10;
	}
}
}
