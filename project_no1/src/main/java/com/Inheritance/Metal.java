package com.Inheritance;

import java.util.Scanner;

public class Metal {
	private String name, color;
	private int boiling_point, Melting_point;
	Scanner sc = new Scanner(System.in);

	public Metal() {

	}

	public Metal(String name, String color, int boil_point, int Melting_point) {
		setBoiling_point(boil_point);
		setColor(color);
		setMelting_point(Melting_point);
		setName(name);
		Showproperties();
	}

	public void Accept_properties() {
		System.out.println("enter name of metal");
		setName(sc.next());
		System.out.println("enter color of metal");
		setColor(sc.next());
		System.out.println("enter boiling point of metal");
		setBoiling_point(sc.nextInt());
		System.out.println("enter melting point of metal");
		setMelting_point(sc.nextInt());
	}

	public void Showproperties() {
		System.out.println("Metal Properties");
		System.out.println("Name	" + getName());
		System.out.println("Color	" + getColor());
		System.out.println("Boiling Point	" + getBoiling_point());
		System.out.println("Melting Point	" + getMelting_point());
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

	public int getBoiling_point() {
		return boiling_point;
	}

	public void setBoiling_point(int boiling_point) {
		this.boiling_point = boiling_point;
	}

	public int getMelting_point() {
		return Melting_point;
	}

	public void setMelting_point(int melting_point) {
		Melting_point = melting_point;
	}

}
