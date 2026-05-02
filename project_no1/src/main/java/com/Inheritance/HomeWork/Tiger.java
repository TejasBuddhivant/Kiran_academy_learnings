package com.Inheritance.HomeWork;

import java.util.Scanner;

/*-create a class Tiger 
- it is sub class of Animal--check--
- define properties of Tiger - tiger_type
- used encapsulation --check--
- define non-parameterized constructor--check-- 
- define parameterized constructor  --check--
- define a method to accept properties of Tiger --check--
- define a method to show properties of Tiger--check--*/
public class Tiger extends Animal {
	private String tiger_type;

	public Tiger(String tigerT, String name, String Acolor, String Asound, String food_t) {
		setTiger_type(tigerT);
		setName(name);
		setColor(Acolor);
		setSound(Asound);
		setFood_type(food_t);
		Show_Data();
		System.out.println("Type of type" + getTiger_type());
	}

	public Tiger() {

	}

	public void AcceptDataTiger() {
		AcceptData();
		Scanner tt = new Scanner(System.in);
		System.out.println("Enter Tiger Type");
		setTiger_type(tt.next());
	}

	public void ShowDataTiger() {
		Show_Data();
		System.out.println("Type of type" + getTiger_type());
	}

//getters and setters
	public String getTiger_type() {
		return tiger_type;
	}

	public void setTiger_type(String tiger_type) {
		this.tiger_type = tiger_type;
	}

}
