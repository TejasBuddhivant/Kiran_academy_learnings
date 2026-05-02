package com.AbstaractClasses.Practice;



public class Circle extends Shape {
@Override
public double calculate_area(double redius) {
	double Circle= (3.14*redius)*2;
	return Circle;
}

public double calculate_perimeter(double lenght, double width) {
	double rectangle= lenght * width;
	return rectangle;
}
public void calculate_perimeter() {
	System.out.println("i dont know");
}
}