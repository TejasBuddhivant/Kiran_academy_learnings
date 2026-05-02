package com.FileHandelingA.Serialization;

import java.io.Serializable;

public class Student implements Serializable {
    private int SAge;
    private String Sname;

    public Student(int SAge,String Sname) {
        this.SAge = SAge;
        this.Sname= Sname;
    }

    @Override
    public String toString() {
        return "Student{" +
                "SAge=" + SAge +
                ", Sname='" + Sname + '\'' +
                '}';
    }

    public int getSAge() {
        return SAge;
    }

    public void setSAge(int SAge) {
        this.SAge = SAge;
    }
}
