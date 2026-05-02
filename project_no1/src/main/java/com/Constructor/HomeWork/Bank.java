package com.Constructor.HomeWork;

import java.util.Scanner;

/* create a class Bank 
- define properties of Bank  --check
- accountNumber,balance,holdername,pin;--check
- define non-parameterized and parameterized constructor --check
- used encapsulation --check
- define a method to accept properties --check
- define a method to show properties --check
- define a method to show balance only--check
- define a method to deposite amount  --check
	- if pin is correct then amount will deposite --check 
	- and amount should not 0 and less than 0 --check
- define a method to withdraw amount 
	- if pin is correct then amount will withdraw
	- and amount should not 0 and less than 0 
	- and not above than balance 

- create a class BankMain
- define a main() method 
- create object of Bank anc call corresponding method */

public class Bank {
	private String accountNumber;
	private double balance=1000;
	private String holdername;
	private int pin;
	Scanner sc= new Scanner(System.in);
	public Bank(){
		ChooseOperation();
		AffterFirstOption();
	}
	public Bank(String Acnum, String AcName,double AcBal,int Acpin) {
		setAccountNumber(Acnum);
		setHolderName(AcName);
		setBalance(balance+AcBal);
		setPin(Acpin);
		AffterFirstOption();
		
	}
	public void setAccountNumber(String AccNum) {
		accountNumber = AccNum;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setBalance(double AccBal) {
		balance = AccBal;
	}
	public double getBalance() {
		return balance;
	}
	public void setHolderName(String AccHolder) {
		holdername= AccHolder;
	}
	public String getHolderName() {
		return holdername;
	}
	public void setPin(int Accpin) {
		pin = Accpin;
	}
	
	public int getPin() {
		return pin;
	}
	public void AcceptProperties() {
	System.out.println("Enter Name	:");
	setHolderName(sc.next());
	System.out.println("Enter Bank Account number	:");
	setAccountNumber(sc.next());
	System.out.println("Enter Pin :");
	setPin(sc.nextInt());
	}
	public void ShowProperties() {
		System.out.println();
		System.out.println("------------------------------------");
		System.out.println("-------WELCOME TO BANK OF TEJ-------");
		System.out.println("------------------------------------");
		System.out.println("Here is your details	:"); 
		System.out.println("User Name	:"+getHolderName());
		System.out.println("User Account Number	:"+getAccountNumber());
		ShowBankBalance();
		
	}
	public void ShowBankBalance() {
		System.out.println("User Bank Balance	:"+getBalance());	
	}
	public void DepositeAmount() {

		System.out.println("Enter the pin	:");
		int Dpin= sc.nextInt();
		if(getBalance()>=0) {
			if(Dpin==getPin()) {
			System.out.println("Pin is Correct");
			System.out.println("Now Enter Ammount :");
			long DAmmount= sc.nextLong();
			setBalance(balance+DAmmount);
			System.out.println("Your Ammount is Deposited");
			System.out.println("Your Avalable Balnce:");
			System.out.println(getBalance());
			}
			else{
				System.err.println("----WRONG PIN-------");
			}
		}
		else{
			System.err.println("----ACCOUNT BALANCE IS INSUFFICIANT -------"+getBalance());
		}
	}
	
	/* - define a method to withdraw amount 
	- if pin is correct then amount will withdraw
	- and amount should not 0 and less than 0 
	- and not above than balance */
	public void WithdrawAmount() {

		System.out.println("Enter the pin	:");
		int Dpin= sc.nextInt();
		if(getBalance()>=0) {
			if(Dpin==getPin()) {
			System.out.println("Pin is Correct");
			System.out.println("Now Enter Ammount For Withdraw :");
			long DAmmount= sc.nextLong();
			if(DAmmount<=balance) {
			setBalance(balance-DAmmount);
			System.out.println("Your Ammount has been withdraw");
			System.out.println("Your Avalable Balnce:");
			System.out.println(getBalance());
			}
			else if (DAmmount>=balance) {
				System.err.println("----ACCOUNT BALANCE IS INSUFFICIANT -------"+getBalance());
			}
			else{
				System.err.println("----WRONG PIN-------");
			}
			}
		}
		else{
			System.err.println("----ACCOUNT BALANCE IS INSUFFICIANT -------"+getBalance());
		}
	}
public void ChooseOperation() {
		
System.out.println("WELCOME TO BANK OF TEJ");
System.out.println("----------------------");

System.out.println("CHOOSE Operation You want to perform :");
System.out.println("Accept User Details	: 1");
System.out.println("Deposit Ammount Enter	: 2");
System.out.println("Show Account Details	: 3");
System.out.println("Show Bank Balance	: 4");
System.out.println("Withdraw Ammount Enter	: 5");
int val=sc.nextInt();
switch (val) {
case 5: {
	WithdrawAmount();
	break;
}
case 2: {
	DepositeAmount();
	break;
}
case 3: {
	ShowProperties();;
	break;
}
case 4: {
	ShowBankBalance();
	break;
}
case 1: {
	AcceptProperties();
	break;
}
default:
	System.err.println("Unexpected value: " +val );
}
}

public void AffterFirstOption() {
		
		System.out.println("WELCOME TO BANK OF TEJ");
		System.out.println("----------------------");
	
		System.out.println("CHOOSE Operation You want to perform :");
		//System.out.println("Accept User Details	: 1");
		System.out.println("Deposit Ammount Enter	: 2");
		System.out.println("Show Account Details	: 3");
		System.out.println("Show Bank Balance	: 4");
		System.out.println("Withdraw Ammount Enter	: 5");
		int val=sc.nextInt();
		switch (val) {
		case 5: {
			WithdrawAmount();
			break;
		}
		case 2: {
			DepositeAmount();
			break;
		}
		case 3: {
			ShowProperties();;
			break;
		}
		case 4: {
			ShowBankBalance();
			break;
		}
		default:
			System.err.println("Unexpected value: " +val );
		}
	
}
}
