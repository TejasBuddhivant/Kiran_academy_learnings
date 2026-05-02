package com.Saturday.Looping;

public class QuestionNo7 {
public int ReturnCount(int No) {
	int Count=0;
	while(No>0) {
		int n=No%10;
		Count++;
		No/=10;
	}
	return Count;
}
public int Powerof(int no,int Count) {
	int Power=1;
	for(int i=0;i<Count;i++) {
//		Power=no*no;
		Power*=no;

	}
	return Power;
}
public void CheckArmstrong(int No,int Count) {
	int sum=0;
	int Original= No;
	while(No>0) {
		int n=No%10;
		sum+=Powerof(n, Count);
		No/=10;
	}
	
	if(Original==sum) {
		System.out.println("Number is ArmStrong"+sum);
	}
	else {
		System.out.println("Number is not ArmStrong"+sum);
	}
}
public static void main(String[] args) {
	QuestionNo7 o1= new QuestionNo7();
	int count=o1.ReturnCount(153);
//	System.out.println(o1.Powerof(5, 3));
	o1.CheckArmstrong(153, count);
}
}
