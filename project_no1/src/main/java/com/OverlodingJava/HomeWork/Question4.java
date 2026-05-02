package com.OverlodingJava.HomeWork;

public class Question4 {
public void VarrArg(int...a) {
	for(int i=0;i<a.length;i++) {
		System.out.println(i);
	}
}
public void VarrArg(char...a) {
	for(int i=0;i<a.length;i++) {
		System.out.println(a);
	}
}
public static void main(String[] args) {
	Question4 sc= new  Question4();
	sc.VarrArg(1,2,3,4,56,7);
	sc.VarrArg('a','b','c');

}
}
