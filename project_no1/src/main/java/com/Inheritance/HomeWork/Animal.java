package com.Inheritance.HomeWork;

import java.util.Scanner;

/*write a program for following task 
- create a class Animal --check--
	- define properties of Animal - name,color,sound,food_type--check--
	- used encapsulation --check--
	- define non-parameterized constructor--check-- 
	- define parameterized constructor  --check--
	- define a method to accept properties of Animal 
	- define a method to show properties of Animal 

 */

public class Animal {
	private String Aname, Acolor, Asound, Afood_type;

	public Animal(String name, String Acolor, String Asound, String food_t) {
		setName(name);
		setColor(Acolor);
		setSound(Asound);
		setFood_type(food_t);
		Show_Data();
	}

	public Animal() {

	}

	public void AcceptData() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name of Animal");
		setName(sc.next());
		System.out.println("Enter Color of " + getName());
		setColor(sc.next());
		System.out.println("Enter Sound of " + getName());
		setSound(sc.next());
		System.out.println("Enter What food " + getName() + " eat");
		setFood_type(sc.next());
	}

	public void Show_Data() {
		System.out.println("Animal Details ");
		System.out.println("Animal Name" + getName());
		System.out.println("Animal Color" + getColor());
		System.out.println("Animal Sound" + getSound());
		System.out.println("Animal Food type" + getFood_type());
	}

//Getters and setters
	public String getName() {
		return Aname;
	}

	public void setName(String name) {
		this.Aname = name;
	}

	public String getColor() {
		return Acolor;
	}

	public void setColor(String color) {
		this.Acolor = color;
	}

	public String getSound() {
		return Asound;
	}

	public void setSound(String sound) {
		this.Asound = sound;
	}

	public String getFood_type() {
		return Afood_type;
	}

	public void setFood_type(String food_type) {
		this.Afood_type = food_type;
	}

}
