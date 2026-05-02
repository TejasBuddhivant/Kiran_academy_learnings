package com.Banking_System;

//PremiumSavingsAccount → inherits from SavingsAccount (additional benefits, higher limits)
public class PremiumSavingAccount extends SavingAccount {
    @Override
    public double getIntersetRate() {
        return super.getIntersetRate();
    }

    //Additional Benefits of Premium
    @Override
    public void LoanCalculator(double PrinclpleAmt, int NoOfYears){
        System.out.println("Welcome To Tej Bank");
        double PrimiumInterest=getIntersetRate()-2.00;
        double LoanAmt=PrinclpleAmt*PrimiumInterest*NoOfYears/100;
        System.out.println("Your Loan Amount is With Premium Benefits :"+LoanAmt);
    }

    @Override
    public void Withdrow (long AccNum,double Amt){
        if(getAccNumber()==AccNum && Amt>0.00 && Amt<100000.00){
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
