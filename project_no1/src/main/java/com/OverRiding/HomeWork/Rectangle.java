package com.OverRiding.HomeWork;

public class Rectangle extends Shape{
	@Override
	public void CalculateArea() {
		int l= 14;
		int b= 7;
		int CircleArea=l*b;
		
		System.out.println("Area of Rectangle is	:"+CircleArea);
	}
	}