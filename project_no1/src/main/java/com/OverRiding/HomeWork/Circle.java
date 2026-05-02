package com.OverRiding.HomeWork;

public class Circle extends Shape{
@Override
public void CalculateArea() {
	double Pi=3.14;
	int r= 5;
	double CircleArea=(Pi*r)*2;
	
	System.out.println("Area of Circle is	:"+CircleArea);
}
}
