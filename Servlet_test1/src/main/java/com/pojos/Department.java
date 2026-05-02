package com.pojos;

public class Department {
private int deptID;
private String dept_name;
private String dept_desgnation;


public Department(int deptID, String dept_name, String dept_desgnation) {
	super();
	this.deptID = deptID;
	this.dept_name = dept_name;
	this.dept_desgnation = dept_desgnation;
}
public Department() {
	
}
@Override
public String toString() {
	return "Department [deptID=" + deptID + ", dept_name=" + dept_name + ", dept_desgnation=" + dept_desgnation + "]";
}
public int getDeptID() {
	return deptID;
}
public void setDeptID(int deptID) {
	this.deptID = deptID;
}
public String getDept_name() {
	return dept_name;
}
public void setDept_name(String dept_name) {
	this.dept_name = dept_name;
}
public String getDept_desgnation() {
	return dept_desgnation;
}
public void setDept_desgnation(String dept_desgnation) {
	this.dept_desgnation = dept_desgnation;
}

}
