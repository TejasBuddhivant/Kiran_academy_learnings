package com.AbstaractClasses.Practice;
/*WAP to create an abstract class shape with abstract methods calculate_area() and calculate_perimeter(). create subclass circle and triangle that extend the shape class and implement the respective methods to calculate the area and perimeter of each shape.*/
public class QuestionNo2Main extends Triangle{
public static void main(String[] args) {
	Triangle a1= new QuestionNo2Main();
	double tri = a1.calculate_perimeter(10, 5);
	System.out.println(tri);
	Circle a2= new Circle();
	double cir=a2.calculate_area(6);
	System.out.println(cir);
}
}
