package com.Constructor.HomeWork;

import java.util.Scanner;

public class Car {
private String Model="null";
private int year=2025;
public String getModel() {
	return Model;
}
public void setModel(String model) {
	Model = model;
}
public int getYear() {
	return year;
}
public void setYear(int year) {
	this.year = year;
}
public Car() {
	getDetails();
	showDetails();
}
public void showDetails() {
	System.out.println("Model of Car is"+getModel());
	System.out.println("Year "+getYear());
}
public void getDetails() {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter Name of car");
	System.out.println("enter year of car");
	setModel(sc.next() );
	setYear(sc.nextInt());
}
}
