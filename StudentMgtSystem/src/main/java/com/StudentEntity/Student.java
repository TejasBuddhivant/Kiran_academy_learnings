package com.StudentEntity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.Set;

@Entity
@Table(name = "Student")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int StudentID;
    private String StudentName;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "DeptID", nullable = true)
    private Department department;


//    This is for Many to many mapping for courses in theprogram
    @ManyToMany(cascade = CascadeType.ALL)
            @JoinTable(
                    name = "StudentCourse",
                    joinColumns = {
                            @JoinColumn(name = "StudentID")
                    },
                    inverseJoinColumns = {
                            @JoinColumn(name = "CourseID")

                    }
            )
    Set<Course> courseSet;

//    This is for One to One mapping for student Login
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "student_Login")
    private StudentLogin studentat;

}
