package com.Entity;

public class Employee {
    private int EmpID;
    private String EmpName;
    private String EmpDesignation;
    private double EmpSalary;

    public String getEmpDesignation() {
        return EmpDesignation;
    }

    public void setEmpDesignation(String empDesignation) {
        EmpDesignation = empDesignation;
    }

    public int getEmpID() {
        return EmpID;
    }

    public void setEmpID(int empID) {
        EmpID = empID;
    }

    public String getEmpName() {
        return EmpName;
    }

    public void setEmpName(String empName) {
        EmpName = empName;
    }

    public double getEmpSalary() {
        return EmpSalary;
    }

    public void setEmpSalary(double empSalary) {
        EmpSalary = empSalary;
    }

    public Employee( int empID, String empName, double empSalary,String empDesignation) {
        EmpDesignation = empDesignation;
        EmpID = empID;
        EmpName = empName;
        EmpSalary = empSalary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                ", EmpID=" + EmpID +
                ", EmpName='" + EmpName + '\'' +
                "EmpDesignation='" + EmpDesignation + '\'' +
                ", EmpSalary=" + EmpSalary +
                '}';
    }

    public Employee() {
    }
}
