package com.MethodsInJAVA.ClassRoomProbleam;

public class Factorial {
//public int Fact(int a) {
//	int num=4,k=1;
//	while(k<=a) {
//		num*=k;
//	k++;
//	
//}
//	return num;
//}
	public int Fact(int a) {
	    int num = 1, k = 1;   // factorial must start from 1
	    while (k <= a) {
	        num *= k;
	        k++;
	    }
	    return num;
	}

}
