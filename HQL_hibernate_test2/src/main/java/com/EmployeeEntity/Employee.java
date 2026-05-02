package com.EmployeeEntity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "HQL_employee")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int EmpID;
    private String EmpName;
    private String EmpDesignation;
    private double EmpSalary;
}
