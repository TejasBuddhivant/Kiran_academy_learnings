package com.Interface.Homework;
//Write a Java program to create an interface Shape with the getArea() method. Create three classes Rectangle, Circle, and Triangle that implement the Shape interface. Implement the getArea() method for each of the three classes.

public class AreaMain {
public static void main(String[] args) {
	Rectangle a1= new Rectangle();
	Triangle a2= new Triangle();
	System.out.println(a1.getArea(10, 5));
	System.out.println(a2.getArea(10, 4));
}
}
