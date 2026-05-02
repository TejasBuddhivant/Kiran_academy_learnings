package com.HomeWorkEleventhOctomber;

public class QuestionNo1 {
//	. write a program to print follwing series 
//	- print 10 number of each series 
//	a) 1 2 3 4 5.....  check
//	b) 1 3 5 7 9....   check
//	c) 2 4 6 8 10....  check
//	d) 1 4 9 16 25....
//	e) 1 8 27 64 125....
//	f) 1 -2 3 -4 5 -6.... check
//	g) -1 2 -3 4 -5 6.... check
//	h) 1 3 6 10 15 21....
//	i) 1 6 12 20 30 42.... check
//
	public static void main(String[] args) {
		
//		probleam no a answer
		
//		for(int k=1;k<=10;k++) {
//			System.out.println(k);
//		}
		
		
//		probleam no b answer
//		for(int k=1;k<=10;k+=2) {
//			System.out.println(k);
//		}
		
//		probleam no c answer
		
//		for(int k=1;k<=10;k++) {
//			if(k%2==0) {
//				System.out.println(k);
//			}
//		}
		
		
//		probleam no d answer

//		int odd=0;
//		int series=0;
//		for(int k=1;k<=10;k++) {
//			if(k%2!=0) {
//				odd=k;
////				System.out.println(odd);
//			}
//			series=odd+k;
//			System.out.println(series);
////			System.out.println(k);
////			System.out.println(series);
//		}
		
		//probleam no f answer 
//		int negative=0;
//		for(int k=1;k<=10;k++) {
//			if(k%2==0) {
//			negative=k-k-k;
//				System.out.print(" "+negative+" ");
//				
//				continue;
//			}
//			System.out.print(k);
//		}
		
		//probleam no g answer
//		int negative=0;
//		for(int k=1;k<=10;k++) {
//			if(k%2!=0) {
//				negative=k-k-k;
//				System.out.print(" "+negative+" ");
//				continue;
//			}
//			System.out.print(k);
//		}
		
		// probleam no i 
		
		int sq=0, n1=0;
		for(int k=0;k<=10;k++) {
			if(k==1) {
				System.out.println(k);
			}
			else
			{
				sq=k*k;
				n1=sq+k;
				System.out.println(n1);
			}
		}
	}
}
