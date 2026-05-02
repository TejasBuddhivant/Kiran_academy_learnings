package com.Interface.Homework;

public class Triangle implements Shape{
@Override
public double getArea(double base, double height) {
	return (base * height) / 2;
}
}
