package com.Interface.Homework;

import java.util.Scanner;

public class BankMain {
	public void SelectOperation() {
		Scanner sc= new Scanner(System.in);
		Bank B1= new Bank();
		Savings_Account S1= new Savings_Account();
		System.out.println("Welcome to Tej Bank");
		System.out.println("What you like to do Today");
		System.out.println("1> Create New Users");
		System.out.println("2> Deposit Ammount");
		System.out.println("3> Withdraw Ammount");
		System.out.println("4> Calculate Simple Interest");
		System.out.println("5> View Balance");
		int key = sc.nextInt();
		switch (key) {
		case 1: {
			B1.AcceptUserArray();
			break;
		}
		case 2:{
			System.out.println("Enter Bank Account No");
			int BankAc=sc.nextInt();
			System.out.println("Enter Pin");
			int BankPin=sc.nextInt();
			System.out.println("Enter how much Ammount you want to Deposit");
			double Amt= sc.nextDouble();
			S1.Deposit_Amt(BankAc, BankPin, Amt);
			break;
		}
		case 3:{
			System.out.println("Enter Bank Account No");
			int BankAc=sc.nextInt();
			System.out.println("Enter Pin");
			int BankPin=sc.nextInt();
			System.out.println("Enter how much Ammount you want to Withdraw");
			double Amt= sc.nextDouble();
			S1.Witdraw_Amt(BankAc, BankPin, key);
			break;
		}
		case 4:{
			System.out.println("Enter What ammount you want from bank");
			double Pamt=sc.nextDouble();
			System.out.println("Enter how much percent interest bank is offering");
			double Rint=sc.nextDouble();
			System.out.println("How many year you want that Loan");
			int NYear= sc.nextInt();
			S1.Calculate_Interest(Pamt, Rint, NYear);
		}
		case 5:{
			System.out.println("Enter Bank Account No");
			int BankAc=sc.nextInt();
			System.out.println("Enter Pin");
			int BankPin=sc.nextInt();
			S1.View_Balance(BankAc, BankPin);
			break;
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + key);
		}
	}
 public static void main(String[] args) {
	BankMain a1= new BankMain();
	a1.SelectOperation();
}
}
