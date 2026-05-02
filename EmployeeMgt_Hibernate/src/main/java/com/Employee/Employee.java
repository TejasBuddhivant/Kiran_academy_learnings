package com.Employee;

//import jakarta.persistence.*;
import lombok.*;

import javax.persistence.*;

@Entity
@Table(name = "HQL_employee")
@Getter
@Setter
//@ToString(exclude = "employeeattendance,department")

@AllArgsConstructor
@NoArgsConstructor     // instead of writing these annotations write only this annotation
//@Data
public class Employee {
    @Id
    private int EmpID;
    private String EmpName;
    private int EmpAge;
    private String EmpDesignation;
    private double EmpSalary;
    private String EmpUserName;
    private String EmpPassword;
    private boolean Islogin;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "emp_attendance_id")
    private EmployeeAttendance EmpAttendance;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "Department_Id", nullable = true)
    private Department department;

}

