package com.OverRiding.HomeWork;

public class Triangle extends Shape{
	@Override
	public void CalculateArea() {
		
		int b= 6, h=5;
		double CircleArea=1/2*b*h;
		
		System.out.println("Area of Triangle is	:"+CircleArea);
	}
	}
