package HomeWork;

public class ClassHomeworkNo3 {

	public static void main(String[] args) {
		//this is program to print the fibonnaci series from 0 to 10;
		int no1=0,no2=1,no3=0;
//		int fib=0;
		for(int k=0;k<=10;k++) {
//			fib = k;
//			k++;
//			fib=fib+k;
//			System.out.println(fib);
//			
//			k--;
			
			no3=no1+no2;
			System.out.println(no3);
			no1=no2;
			no2=no3;
		}

		
	}
}
