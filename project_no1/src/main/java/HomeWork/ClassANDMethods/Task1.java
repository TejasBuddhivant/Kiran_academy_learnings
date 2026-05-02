package HomeWork.ClassANDMethods;

public class Task1 {
public int sumOfdigit(int num) {
	int y=num;
	
	int sum=1;
	while(y>0) {
		int n=y%10;
		sum+=n;
		y/=10;
		
	}
	return sum;
}
}
