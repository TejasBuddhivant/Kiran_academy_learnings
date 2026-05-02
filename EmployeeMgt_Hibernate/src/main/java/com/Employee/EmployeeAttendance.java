package com.Employee;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.*;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Entity
@Getter
@Setter
@ToString(exclude = "employee")
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeAttendance {
    @Id
    private int EmployeeAttendance;
    @Min(value=0,message="Emp days cannot be negative")
    @Max(value=24,message="Emp days cannot exceed 24")
    private int EmpDays;
    @Min(value=1,message="year month cannot be negative")
    @Max(value=12,message="year month cannot exceed 12")
    private int MonthNumber;

    @OneToOne(mappedBy = "EmpAttendance")
    @JoinColumn(name = "employee_emp_id")
    private Employee employee;

}
