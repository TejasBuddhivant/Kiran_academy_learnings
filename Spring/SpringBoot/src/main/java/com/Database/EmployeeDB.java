package com.Database;

import com.Entity.Employee;

import java.util.ArrayList;

public class EmployeeDB {
    static  ArrayList<Employee> list=new ArrayList<>();

    public static ArrayList<Employee> GiveEmployeeList(){

        list.add(new Employee(1,  "Tejas",   20000, "Dev"));
        list.add(new Employee(2,  "Amit",    25000, "Tester"));
        list.add(new Employee(3,  "Rohit",   30000, "HR"));
        list.add(new Employee(4,  "Sneha",   28000, "Dev"));
        list.add(new Employee(5,  "Priya",   35000, "Manager"));
        list.add(new Employee(6,  "Karan",   22000, "Support"));
        list.add(new Employee(7,  "Neha",    27000, "Tester"));
        list.add(new Employee(8,  "Rahul",   40000, "DevOps"));
        list.add(new Employee(9,  "Anjali",  32000, "HR"));
        list.add(new Employee(10, "Vikas",   45000, "Architect"));

        return list;
    }
}
