package HomeWork;

public class Classhomeworkno2 {

	public static void main(String[] args) {
		int sum=0,square=0;
		
	 for(int k=31;k<=41;k++) {
		 if(k%2!=0) {
			 square=k*k;
			 sum+=square;
		 }
	 }
	 System.out.println(sum);
	}
}
