package HomeWork;

public class sumof21to41 {
public static void main(String[] args) {
	int sum =0;
	for(int k =21 ; k<=41;k++) {
		System.out.println(sum+" + "+k);
		
		sum+=k;
		System.out.println(" : "+sum);
	}
	System.out.println("total sum is "+sum);
}
}
