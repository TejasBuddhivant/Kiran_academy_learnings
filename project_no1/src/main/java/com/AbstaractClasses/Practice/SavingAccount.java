package com.AbstaractClasses.Practice;

public class SavingAccount extends BankAccount{
	private double deposit_amount=1000;
	@Override
	public double deposit(double paisa) {
		double originalAmt= this.deposit_amount;
		double depositedAmt= originalAmt+paisa;
		setDeposit_amount(depositedAmt);
		System.out.println("your Account Balance is	:"+getDeposit_amount());
		return depositedAmt;
	}
	@Override
	public double withdraw(double paisa) {
		if(paisa<=this.deposit_amount) {
			double originalAmt= this.deposit_amount;
			double WithdrowlAmt=getDeposit_amount()-paisa;
			setDeposit_amount(WithdrowlAmt);
			System.out.println("your Account Balance is	:"+getDeposit_amount());
			return WithdrowlAmt;}
			else {
				System.out.println("in sufficient balance");
				return 0;
			}
	}
	
	public double getDeposit_amount() {
		return deposit_amount;
	}
	public void setDeposit_amount(double deposit_amount) {
		this.deposit_amount = deposit_amount;
	}
	
}
