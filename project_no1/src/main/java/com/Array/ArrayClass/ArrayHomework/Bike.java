package com.Array.ArrayClass.ArrayHomework;

import java.util.Scanner;

public class Bike {
//	1. create a class Bike --check--
//	- define a properties of Bike --check--
//	- 
//	- define a non-parameterized constructor --check--
//	- define a parameterized constructor --check--
//	- used encapsulation --check--
//	- define a method to accept bike properties --check--
//	- define a method to show bike properties --check--
//	- define an array of Bike - with size 10 
//	- define a method to accept properties in bike array--check-- 
//	- define a method to show properties from bike array--check-- 
//	- define a method to sort bike array by price from higher to lower
	
//- create a class BikeMain
//	- define a main() method 
//	- call method of array only 
	
	private int BikeModelNo;
	private String BikeName;
	private double BikePrize;
	Scanner sc= new Scanner(System.in);
	
	private static Bike B[]=new Bike[2];
	public void AcceptBikeArray() {
		for(int i=0;i<B.length;i++) {
			B[i]=new Bike();
			B[i].AcceptProperties();
		}
	}
	public static void ShowBikeArray() {
		for(int i=0;i<B.length;i++) {
			B[i].ShowProperties();
		}
	}
	public Bike(int BNo,String Bname,double Bprize) {
		setBikeModelNo(BNo);
		setBikeName(Bname);
		setBikePrize(Bprize);
		ShowProperties();
	}
	public Bike() {
//		AcceptProperties();
//		ShowProperties();
	}
	public void AcceptProperties() {
		System.out.println("Enter Bike No:");
		int Bno=sc.nextInt();
		setBikeModelNo(Bno);
		System.out.println("Enter Bike Name:");
		String Bname=sc.next();
		setBikeName(Bname);
		System.out.println("Enter Bike Price");
		double Bprize=sc.nextDouble();
		setBikePrize(Bprize);
	}

	public void SortBikeByPrice() {
		for(int i=0;i<B.length;i++) {
			for(int j=i+1;j<B.length;j++) {
				if(B[i].getBikePrize()<B[j].getBikePrize()) {
					Bike b1= B[i];
					B[i]=B[j];
					B[j]=b1;
				}
			}
		}
		ShowBikeArray();
	}
	public void ShowProperties() {
		System.out.println("Bike Number	:"+getBikeModelNo());
		System.out.println("Bike Name	:"+getBikeName());
		System.out.println("Bike Prize	:"+getBikePrize());
	}
	public int getBikeModelNo() {
		return BikeModelNo;
	}
	public void setBikeModelNo(int bikeModelNo) {
		BikeModelNo = bikeModelNo;
	}
	public String getBikeName() {
		return BikeName;
	}
	public void setBikeName(String bikeName) {
		BikeName = bikeName;
	}
	public double getBikePrize() {
		return BikePrize;
	}
	public void setBikePrize(double bikePrize) {
		BikePrize = bikePrize;
	}
	
}
