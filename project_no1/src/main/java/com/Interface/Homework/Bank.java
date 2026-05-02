package com.Interface.Homework;

import java.util.Scanner;

public class Bank {
	private int BankAccountNo;
	private String UserFullName;
	private String UseAddress;
	private long UserMobileNo;
	private static double BankBalance = 1000;
	private int Pin;
//here we are create array of class bank to get users list in it;
	public static Bank arr[] = new Bank[10];

	// now here we created method to add user in array
	public static void AcceptUserArray() {
		for (int i = 0; i < arr.length; i++) {
			arr[i] = new Bank();
			arr[i].AcceptUserDetails();
		}
	}

	// here we created method the full array to users
	public static void ShowUserArray() {
		for (int i = 0; i < arr.length; i++) {
			arr[i].ShowUserData();
		}
	}

//now we are creating new method for adding the users 
	public void AcceptUserDetails() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome To Tej Bank");
		System.out.println("Enter Your Details	:");
		System.out.println("Enter Name	:");
		setUserFullName(sc.next());
		System.out.println("Enter Mobile Number	:");
		setUserMobileNo(sc.nextLong());
		System.out.println("Enter Address	:");
		setUseAddress(sc.next());
		System.out.println("Enter Bank Account Number	:");
		setBankAccountNo(sc.nextInt());
		System.out.println("Enter Pin	:");
		setPin(sc.nextInt());

	}

	// here we created method for showing the data
	public void ShowUserData() {
		System.out.println("-------------------------");
		System.out.println("---Wlecome To Tej Bank---");
		System.out.println("User Bank Acc NO:" + getBankAccountNo());
		System.out.println("User Pin Code	:" + getPin());
		System.out.println("User Bank Bal	:" + getBankBalance());
		System.out.println("User Name		:" + getUserFullName());
		System.out.println("User Mobile No	:" + getUserMobileNo());
		System.out.println("User Address	:" + getUseAddress());
		System.out.println("-------------------------");

	}

	public Bank() {

	}

//here we are created getters and setters for storing the value in filds
	public int getBankAccountNo() {
		return BankAccountNo;
	}

	public void setBankAccountNo(int bankAccountNo) {
		BankAccountNo = bankAccountNo;
	}

	public String getUserFullName() {
		return UserFullName;
	}

	public void setUserFullName(String userFullName) {
		UserFullName = userFullName;
	}

	public String getUseAddress() {
		return UseAddress;
	}

	public void setUseAddress(String useAddress) {
		UseAddress = useAddress;
	}

	public long getUserMobileNo() {
		return UserMobileNo;
	}

	public void setUserMobileNo(long userMobileNo) {
		UserMobileNo = userMobileNo;
	}

	public int getPin() {
		return Pin;
	}

	public void setPin(int pin) {
		Pin = pin;
	}

	public double getBankBalance() {
		return BankBalance;
	}

	public void setBankBalance(double bankBalance) {
		BankBalance = bankBalance;
	}

}
