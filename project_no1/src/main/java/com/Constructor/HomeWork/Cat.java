package com.Constructor.HomeWork;

public class Cat {
String name;
int age;
 public Cat(String Cname, int Cage) {
	setName(Cname);
	setAge(Cage);
	ShowProp();
}
 public void ShowProp() {
	 System.out.println("Name of Cat is :"+getName());
	 System.out.println("Name of Age is :"+getAge());
 }
 private void setName(String Sname) {
	 name= Sname;
 }
 private String getName() {
	 return name;
 }
 private void setAge(int Age) {
	 age= Age;
 }
 private int getAge() {
	 return age;
 }
 
}
