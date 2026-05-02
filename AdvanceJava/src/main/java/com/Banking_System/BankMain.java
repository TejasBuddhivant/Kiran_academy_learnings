package com.Banking_System;

import java.util.Scanner;

public class BankMain {

    // For Options Method ;
    public void Options(){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter 1 For withdraw Amount");
        System.out.println("enter 2 For Deposit Amount");

        int key=sc.nextInt();
        switch (key){
            case 1:
                System.out.println("Enter 1 for Saving Account");

                System.out.println("enter Account Number");
                long AccNumb=sc.nextLong();
                System.out.println("Enter Withdraw Amount");
                double WithDrawAmt=sc.nextDouble();

        }


    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Welcome To Tej Bank");
        System.out.println("Enter Name :");
        sc.nextLine();
        String Name=sc.nextLine();
        System.out.println("Enter Bank Account Number");
        long BankAccNumber=sc.nextLong();
        System.out.println("Your Account Has Been Created.");
        Account A1=new Account(Name,BankAccNumber,1000);


    }
}
