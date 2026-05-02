package com.QuestionRandom;

import java.util.Scanner;

public class Customer {
    private int CustomerNo;
    private String CustomerName;
    private long CustomerPhone;


    public void AcceptDetails(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter Customer Id");
        setCustomerNo(sc.nextInt());
        System.out.println("Enter Customer Name");
        sc.nextLine();
        setCustomerName(sc.nextLine());
        System.out.println("Enter Customer Phone Number");
        setCustomerPhone(sc.nextLong());
    }
    public void ShowDetails(){
        System.out.println("Customer Details");
        System.out.println("Customer Id :"+this.getCustomerNo());
        System.out.println("Customer Name :"+this.getCustomerName());
        System.out.println("Customer Phone No :"+this.getCustomerPhone());
    }
    @Override
    public String toString() {
        return "Customer{" +
                "CustomerName='" + CustomerName + '\'' +
                ", CustomerNo=" + CustomerNo +
                ", CustomerPhone=" + CustomerPhone +
                '}';
    }

    public Customer() {
    }

    public Customer(String customerName, int customerNo, long customerPhone) {
        CustomerName = customerName;
        CustomerNo = customerNo;
        CustomerPhone = customerPhone;
    }

    public String getCustomerName() {
        return CustomerName;
    }

    public void setCustomerName(String customerName) {
        CustomerName = customerName;
    }

    public int getCustomerNo() {
        return CustomerNo;
    }

    public void setCustomerNo(int customerNo) {
        CustomerNo = customerNo;
    }

    public long getCustomerPhone() {
        return CustomerPhone;
    }

    public void setCustomerPhone(long customerPhone) {
        CustomerPhone = customerPhone;
    }
}
