package com.Constructor.HomeWork;

public class Rectangle {
private int length;
private int width;
public int getLength() {
	return length;
}
public void setLength(int length) {
	this.length = length;
}
public int getWidth() {
	return width;
}
public void setWidth(int width) {
	this.width = width;
}

public Rectangle(int Rlength, int Rwidth) {
	setLength(Rlength);
	setWidth(Rwidth);
	
}
public void AreaofRectangle() {
	int length= getLength();
	int width= getWidth();
	int area= length*width;
	System.out.println("Area of Rectangle is	"+area);
}
public void Showprop() {
	System.out.println("Length of rectangle is "+getLength());
	System.out.println("Width of rectangle is "+getWidth());
}
}
