package com.MethodsInJAVA.ClassRoomProbleam;

public class SumOf10 {
public int sum() {
	int sum=0;
	for(int i=1;i<=10;i++) {
		sum+=i;
		System.out.println(sum);
	}
	return sum;
}
public int fact(int a) {
	int facto=1;
	for(int i=1;i<=a;i++) {
		facto*=i;
		System.out.println(facto);
	}
	return facto;
}
}