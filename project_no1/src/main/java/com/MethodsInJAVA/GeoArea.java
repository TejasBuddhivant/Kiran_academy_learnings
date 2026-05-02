package com.MethodsInJAVA;

public class GeoArea {
public void AreaOfCircle(double radius) {
	double area=3.14*radius*radius;
	System.out.println("Area of Circle :"+area);
}

public void AreaOfRectangle(int length, int breadth) {
	double area = (length*breadth);
	System.out.println("Area of Rectangle :"+area);
}

public void AreaOfSquare(int s) {
	int area=s*s;
	System.out.println("Area of Square :"+area);
}

public void AreaOfCircumferance(int r) {
	double c= 2*(3.14*r);
	System.out.println("THE CIRCUMFERANCE IS :"+c);
}
}
