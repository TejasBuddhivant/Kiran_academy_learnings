package com.AbstaractClasses.Practice;

public class Triangle extends Shape {
	@Override
	public double calculate_area(double redius) {
		double Circle= (3.14*redius)*2;
		return Circle;
	}
	
	public double calculate_perimeter(double base, double height) {
		double Area = (base * height) / 2;
		return Area;
	}
	public void calculate_perimeter() {
		System.out.println("i dont know");
	}
	}
