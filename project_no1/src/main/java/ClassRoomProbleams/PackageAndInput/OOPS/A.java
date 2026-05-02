package ClassRoomProbleams.PackageAndInput.OOPS;

public class A {
public int CountOfDigit(int a) {
	int num=a;
	int count=0;
	if(num!=0) {
		while(num>0) {
			int n= num%10;
			count++;
			num/=10;
		}
	}
	else {
		System.err.println("Number is zero");
	}
	return count;
}
public int PowerOfNumber(int a) {
	int pow=1;
	int num1=a;
	if(num1!=0) {
		pow=num1*num1;
	}
	return pow;
}
}
