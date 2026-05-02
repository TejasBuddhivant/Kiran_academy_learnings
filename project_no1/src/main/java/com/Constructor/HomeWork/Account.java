package com.Constructor.HomeWork;

public class Account {
	private long AccNumber;
	private int AccBalance;
public long getAccNumber() {
		return AccNumber;
	}
	public void setAccNumber(long accNumber) {
		AccNumber = accNumber;
	}
	public int getAccBalance() {
		return AccBalance;
	}
	public void setAccBalance(int accBalance) {
		AccBalance = accBalance;
	}
public Account(long Anumber, int Abal) {
	setAccBalance(Abal);
	setAccNumber(Anumber);
	Check();
}
public void Check() {
	if(getAccBalance() != 0 && getAccNumber()>0) {
		showProp();
	}
	else {
		System.err.println("Incorrect info");
	}
}
public void showProp() {
	System.out.println("Account Number "+getAccNumber());
	System.out.println("Account Balance "+getAccBalance());
	
}

}
