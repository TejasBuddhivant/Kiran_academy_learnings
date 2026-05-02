package com.Constructor.HomeWork;

public class Dog {
String name;
String color;


public Dog(String Dname, String Dcolor) {
	setName(Dname);
	setColor(Dcolor);
	System.out.println("Name of Dog is "+getName());
	System.out.println("Color of Dog is "+getColor());
}
public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public String getColor() {
	return color;
}

public void setColor(String color) {
	this.color = color;
}

}
