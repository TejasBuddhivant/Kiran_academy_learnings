package com.Employee;

import lombok.*;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "Department")
//@ToString(exclude = "HQL_employee")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

//@Data
public class Department {
    @Id
    private int Department_Id;
    private String Department_Name;
    @OneToMany(mappedBy = "department",cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    Set<Employee> set= new HashSet<>();
}
