package com.Constructor.HomeWork;

import java.util.Scanner;

public class AccountMain {
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	long anumber= sc.nextLong();
	int abal= sc.nextInt();
	Account a= new Account(anumber, abal);
}
}
