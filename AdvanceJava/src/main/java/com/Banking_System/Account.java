package com.Banking_System;

//Banking System
//Account → base class (accountNumber, balance)
//
//SavingsAccount → inherits from Account (interestRate)
//
//PremiumSavingsAccount → inherits from SavingsAccount (additional benefits, higher limits)
public class Account {
    private String Name;
    private long AccNumber;
    private double AccBalance;
    public double IntersetRate=5.00;

    //For loan calculator
    public void LoanCalculator(double PrinclpleAmt, int NoOfYears){
        System.out.println("Welcome To Tej Bank");
        double LoanAmt=PrinclpleAmt*IntersetRate*NoOfYears/100;
        System.out.println("Your Loan Amount is :"+LoanAmt);
    }

    public Account(){

    }
    public Account(String Name,long AcNum, double accBalance) {
        this.Name=Name;
        this.AccBalance = accBalance;
        this.AccNumber= AcNum;

    }

    public double getAccBalance() {
        return AccBalance;
    }

    public void setAccBalance(double accBalance) {
        AccBalance = accBalance;
    }

    public long getAccNumber() {
        return AccNumber;
    }

    public void setAccNumber(long accNumber) {
        AccNumber = accNumber;
    }

    public double getIntersetRate() {
        return IntersetRate;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }
}
