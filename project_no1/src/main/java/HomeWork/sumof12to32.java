package HomeWork;

public class sumof12to32 {
public static void main(String[] args) {
	int sum =0;
	for(int k=12; k<=32;k++)
	{
		if(k%2==0) {
			System.out.println(sum+" + "+k);
			sum+=k;
          System.out.println(" :"+sum);
		}
		
	}
	System.out.println(sum);
}
}
