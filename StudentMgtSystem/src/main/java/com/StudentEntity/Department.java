package com.StudentEntity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Department {
    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int DeptID;
    private String DeptName;
    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL ,fetch = FetchType.EAGER)
    Set<Student> StudentList;
}
