package com.Array.ArrayClass.ArrayHomework;
/*4. write a program to change the position of array elements 
e.g.
int y[]={4,1,5,2,0};
Output -: {0,2,5,1,4};*/
public class ArrayReverse {
public static void main(String[] args) {
	int y[]= {4,1,5,2,0};
//	int f[]=new int[y.length];
	int end= y.length-1;
	for(int i=0;i<y.length;i++) {
		int temp=0;
		System.out.print("["+y[i]+"] ");
		temp=y[i];
		y[i]=y[end];
		y[end]=temp;
		end--;
//		System.out.print("["+f[j]+"] ");
	}
}
}
