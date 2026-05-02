package com.ExceptionClasses;

public class Savings_Account extends Bank implements Account {

	@Override
	public void Deposit_Amt(int BankAcc, int Pin,double Rupees) {
		if(Rupees!=0.00) {
		for (int i = 0; i < super.arr.length; i++) {
			if (super.arr[i].getBankAccountNo() == BankAcc && super.arr[i].getPin() == Pin) {
		double originalAmt = super.arr[i].getBankBalance();
		double depositedAmt = originalAmt + Rupees;
		super.arr[i].setBankBalance(depositedAmt);
		System.out.println("your Account Balance is	:" + super.arr[i].getBankBalance());
			}
			}
		}
		else {
			System.out.println("Deposit Ammount Should Not be 0.00");
		}
	}

	@Override
	public void Witdraw_Amt(int BankAcc, int Pin, double Rupees) {
		try {
			for (int i = 0; i < super.arr.length; i++) {
			if (super.arr[i].getBankAccountNo() == BankAcc && super.arr[i].getPin() == Pin) {
				if (Rupees <= super.arr[i].getBankBalance()) {
					double originalAmt = super.arr[i].getBankBalance();
					double WithdrowlAmt = super.arr[i].getBankBalance() - Rupees;
					super.arr[i].setBankBalance(WithdrowlAmt);
					System.out.println("your Account Balance is	:" + super.arr[i].getBankBalance());
				} 
			
				else {
					throw new Insufficent_Bal("Insufficent Balance");
				}
			} 
			else {
				System.out.println("Wrong pin or account number !!!");
			}
		}
		}catch(Insufficent_Bal e){
			System.out.println(e);
		}
	
	}

	@Override
	public void Calculate_Interest(double Principle_amt, double RateOfInt, int NoOfYear) {
		double SimpleInt = (Principle_amt * RateOfInt * NoOfYear) / 100;
		System.out.println("Your interest Ammount is " + SimpleInt);

	}

	@Override
	public void View_Balance(int BankAcc, int Pin) {
		for (int i = 0; i < super.arr.length; i++) {
			if (super.arr[i].getBankAccountNo() == BankAcc && super.arr[i].getPin() == Pin) {
				System.out.println("Successful");
				arr[i].ShowUserData();
			} else {
				System.out.println("Wrong pin or account number !!!");
			}

		}

	}
}