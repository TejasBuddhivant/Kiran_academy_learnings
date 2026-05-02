package ClassRoomProbleams.PackageAndInput.OOPS;

public class SumOfFactorial {
	public void Sum_Of_Factorial(int n) {
		int fact=0;
		while(n>0) {
			int num=n%10;
			 int nu = 1, k = 1; // factorial must start from 1
			 int sum=1;
			    while (k <= num) {
			        nu *= k;
			        k++;
			        sum+=nu;
			    }
			    System.out.print(sum+" ");
			    System.out.println();
			    n/=10;
		}
	}
}
