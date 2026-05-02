package com.QuestionRandom;

public class CustomerMain {
    public static void main(String[] args) {
        Customer c1=new Customer("Tejas",21,23048320);
        Customer c2=new Customer();
        c2.AcceptDetails();
        c2.ShowDetails();
        System.out.println(c1);
    }
}
