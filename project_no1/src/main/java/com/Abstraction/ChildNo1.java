package com.Abstraction;

import java.util.Scanner;

public class ChildNo1 extends ParentClass {
 private int no1;
 private int no2;
 private int choice;
 
 public ChildNo1() {
	 
 }
public void AcceptProperties() {
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter First No");
	setNo1(sc.nextInt());
	System.out.println("Enter Second No");
	setNo2(sc.nextInt());
	System.out.println("----<MAKE CHOICE>----");
	System.out.println("1)Addition");
	System.out.println("2)Subtraction");
	System.out.println("3)Multiplication");
	System.out.println("4)Division");
	System.out.println("5)Modulus");
	System.out.println("----<ENTER CHOICE>----");
	setChoice(sc.nextInt());
	MathOpe();
}

	@Override
	public void MathOpe() {
	switch(getChoice()) {
	case 1: System.out.println("Addition	:"+(getNo1()+getNo2())); break;
	case 2: System.out.println("Subtraction	:"+(getNo1()-getNo2())); break;
	case 3: System.out.println("Multiplication	:"+(getNo1()*getNo2())); break;
	case 4: System.out.println("Division	:"+(getNo1()/getNo2())); break;
	case 5: System.out.println("Modulus	:"+(getNo1()%getNo2())); break;
	default: System.out.println("Error Enter New Number");
	}
	
}

	
	
	public int getNo1() {
		return no1;
	}

	public void setNo1(int no1) {
		this.no1 = no1;
	}

	public int getNo2() {
		return no2;
	}

	public void setNo2(int no2) {
		this.no2 = no2;
	}

	public int getChoice() {
		return choice;
	}

	public void setChoice(int choice) {
		this.choice = choice;
	}
	
}
