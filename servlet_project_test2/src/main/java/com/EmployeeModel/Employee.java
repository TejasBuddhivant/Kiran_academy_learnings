package com.EmployeeModel;

public class Employee {
    private int EmpNo;
    private String EmpName;
    private String EmpDesignation;
    private double EmpSalary;
    private String EmpUserName;
    private String EmpPassword;

    public Employee(String empDesignation, String empName, int empNo, double empSalary) {
        EmpDesignation = empDesignation;
        EmpName = empName;
        EmpNo = empNo;
        EmpSalary = empSalary;
    }
public Employee(){
        super();
}
    @Override
    public String toString() {
        return "Employee{" +
                "EmpDesignation='" + EmpDesignation + '\'' +
                ", EmpNo=" + EmpNo +
                ", EmpName='" + EmpName + '\'' +
                ", EmpSalary=" + EmpSalary +
                ", EmpUserName='" + EmpUserName + '\'' +
                ", EmpPassword='" + EmpPassword + '\'' +
                '}';
    }

    //getters setters
    public String getEmpDesignation() {
        return EmpDesignation;
    }

    public void setEmpDesignation(String empDesignation) {
        EmpDesignation = empDesignation;
    }

    public String getEmpName() {
        return EmpName;
    }

    public void setEmpName(String empName) {
        EmpName = empName;
    }

    public int getEmpNo() {
        return EmpNo;
    }

    public void setEmpNo(int empNo) {
        EmpNo = empNo;
    }

    public double getEmpSalary() {
        return EmpSalary;
    }

    public void setEmpSalary(double empSalary) {
        EmpSalary = empSalary;
    }

    public String getEmpPassword() {
        return EmpPassword;
    }

    public void setEmpPassword(String empPassword) {
        EmpPassword = empPassword;
    }

    public String getEmpUserName() {
        return EmpUserName;
    }

    public void setEmpUserName(String empUserName) {
        EmpUserName = empUserName;
    }
}
