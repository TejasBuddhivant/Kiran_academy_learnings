package com.ExceptionClasses;

public interface Account {
	public abstract void Deposit_Amt(int BankAcc,int Pin,double price);
	public abstract void Witdraw_Amt(int BankAcc,int Pin,double price)throws Insufficent_Bal;
    public abstract void Calculate_Interest(double Principle_amt,double RateOfInt,int NoOfYear);
    public abstract void View_Balance(int BankAcc,int Pin);
}
