package com.DaoImplimentaionLearnings;

import java.util.ArrayList;
import java.util.Scanner;

public class Employee {

        private int Eno;
        private String EName;
        private String Edesignation;
        private double Esalary;

        public Employee() {
        }

        public Employee(String edesignation, double esalary, int eno, String EName) {
            Edesignation = edesignation;
            Esalary = esalary;
            Eno = eno;
            this.EName = EName;
        }


        public void ShowEmployeeDeatials(com.Employee.Employeedeatails e){
            System.out.println("Employee Deatails");
            System.out.println("ID No :"+e.getEno());
            System.out.println("Name :"+e.getEName());
            System.out.println("Designation :"+e.getEdesignation());
            System.out.println("Salary :"+e.getEsalary());
        }
        public void AcceptEmployeeDeatials(){
            Scanner sc= new Scanner(System.in);
            System.out.println("Enter Employee Id");
            setEno(sc.nextInt());
            System.out.println("Enter Employee Name");
            sc.nextLine();
            setEName(sc.nextLine());
            System.out.println("Enter Employee Designation");
            setEdesignation(sc.nextLine());
            System.out.println("Enter Employee Salary");
            setEsalary(sc.nextDouble());
        }

        public String getEdesignation() {
            return Edesignation;
        }

        public void setEdesignation(String edesignation) {
            Edesignation = edesignation;
        }

        public String getEName() {
            return EName;
        }

        public void setEName(String EName) {
            this.EName = EName;
        }

        public int getEno() {
            return Eno;
        }

        public void setEno(int eno) {
            Eno = eno;
        }

        public double getEsalary() {
            return Esalary;
        }

        public void setEsalary(double esalary) {
            Esalary = esalary;
        }

    @Override
    public String toString() {
        return "Employee{" +
                "Edesignation='" + Edesignation + '\'' +
                ", Eno=" + Eno +
                ", EName='" + EName + '\'' +
                ", Esalary=" + Esalary +
                '}';
    }

    public void PrintListEmployee(ArrayList<Employee> list){
            list.stream().forEach(s-> System.out.println(s));
        }

}
