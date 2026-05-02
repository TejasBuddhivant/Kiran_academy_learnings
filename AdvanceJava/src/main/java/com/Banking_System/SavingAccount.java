package com.Banking_System;

public class SavingAccount extends Account{
    public void Deposit(long AccNum,double Amt){
        if(getAccNumber()==AccNum && Amt>0.00){
            System.out.println("Welcome To Tej Bank");
            double MainAccBal= getAccBalance();
            setAccBalance(MainAccBal+Amt);
            System.out.println("Your money is Debited");
            System.out.println("AccountBalance is :"+getAccBalance());
        }
        else {
            System.out.println("Account Number is Incorrect \n Invalid Amount");
        }
    }

    public void Withdrow (long AccNum,double Amt){
        if(getAccNumber()==AccNum && Amt>0.00 && Amt<10000.00){
            System.out.println("Welcome To Tej Bank");
            double MainAccBal= getAccBalance();
            if(MainAccBal>Amt) {
                setAccBalance(MainAccBal - Amt);
                System.out.println("Your money is credited");
                System.out.println("AccountBalance is :" + getAccBalance());
            }
            else {
                System.out.println("Insufficent Balance");
            }
        }
        else {
            System.out.println("Account Number is Incorrect \n Invalid Amount");
        }
    }
}
