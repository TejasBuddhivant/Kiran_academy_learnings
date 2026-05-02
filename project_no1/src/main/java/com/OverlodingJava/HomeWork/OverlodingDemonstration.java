package com.OverlodingJava.HomeWork;

import java.nio.channels.OverlappingFileLockException;

public class OverlodingDemonstration {

	public void AddTwo(int a, int b) {
		System.out.println("Two numbers are	"+a+"	And	"+b);
	}
	public void AddTwo(String a, String b) {
		System.out.println("Two Strings are	"+a+"	And	"+b);
	}
	public static void main(String[] args) {
		OverlodingDemonstration sc= new OverlodingDemonstration();
		sc.AddTwo(12, 15);
		sc.AddTwo("Tejas", "Somnath");
	}
}
