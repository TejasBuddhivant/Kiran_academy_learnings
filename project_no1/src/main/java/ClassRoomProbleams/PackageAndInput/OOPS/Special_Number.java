package ClassRoomProbleams.PackageAndInput.OOPS;

//9. write a program to check the number is "special number" 
//e.g.
//int y=1124
//int r1=1*1*2*4;=8
//int r2=1+1+2+4;=8
public class Special_Number {
public void SpecialNumber(int num) {
	int sum=0;
	int pow=1;
	while(num>0) {
		int n=num%10;
		sum+=n;
		pow*=n;
		num/=10;
	}
	if(sum==pow) {
		System.out.println("Number Is Special :");
		System.out.println("Sum of number is	:"+sum);
		System.out.println("Power of number is  	:"+pow);
	}
	else {
		System.out.println("Number is Not Special :");
		System.out.println("Sum of number is	:"+sum);
		System.out.println("Power of number is		:"+pow);
	}
}
}
