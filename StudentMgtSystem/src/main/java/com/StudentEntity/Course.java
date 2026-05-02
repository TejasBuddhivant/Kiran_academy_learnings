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
public class Course {
    @Id
    private int CourseID;
    private String CourseName;
    @ManyToMany(mappedBy = "courseSet",
    cascade = CascadeType.ALL , fetch = FetchType.EAGER)
    Set<Student> studentSet;
}
