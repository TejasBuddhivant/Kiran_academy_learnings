package com.CollectionFramework.HashhMap;

import java.util.Objects;

public class Employee {
    private  int Eid;
    private String EName;

    public Employee(String name, int id) {
        this.EName = name;
        this.Eid = id;
    }
    @Override
    public int hashCode() {
        return Objects.hash(EName, Eid);
    }

    @Override
    public boolean equals(Object ob){
        if(this==ob)
            return true;

        if (ob==null)
            return false;
        if (getClass()!=ob.getClass())
            return false;

        Employee  other=(Employee) ob;
        return Eid== other.getEid() && Objects.equals(EName,other.getEName());
    }


    @Override
    public String toString(){
        return  "Id :"+Eid+", Employee Name :"+EName;
    }

    public int getEid() {
        return Eid;
    }

    public String getEName() {
        return EName;
    }
}
