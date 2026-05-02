package com.Array.ArrayClass.ArrayHomework;

import java.util.Scanner;

public class JioSavaan {

/*	create a class Jiosaavn --check--
	- define a properties of Jiosaavn --check--
	- properties -> id,name,subscription_amount,language--check--
	- used encapsulation --check--
	- define a non-parameterized constructor --check--
	- define a parameterized constructor --check--
	- define a method to accept properties --check--
	- define a method to show properties --check--
	- define an array of Jiosaavn - with size 10 --check--
	- define a method to accept properties in Jiosaavn array --check--
	- define a method to show properties from Jiosaavn array --check--
	- define a method to sort Jiosaavn array by subscription_amount from lower ot higher--check--

- create a class JiosaavnMain 
	- define a main() method 
	- call method of array only
*/
	private int JioUserNo;
	private String JioUserName;
	private String JioUserPass;
	private double JioMonthPass;
	private String JioUserFavSong;
	private String JioUserLanguage;
	private static JioSavaan arr[]= new JioSavaan[4];
	
	//Here we are declaring constructor and para-meterised constructor
	public JioSavaan(int JUserNo,String JUserName,String JuserPass,double JMonthPass,String JuserFavSong, String JuserLang) {
		setJioMonthPass(JMonthPass);
		setJioUserFavSong(JuserFavSong);
		setJioUserName(JUserName);
		setJioUserNo(JUserNo);
		setJioUserLanguage(JuserLang);
	}
	public JioSavaan() {
		
	}
	
	//here we are writing main code and methods
	public void AcceptUserProperties() {
		
		Scanner scanner= new Scanner(System.in);
		System.out.println("-------Welcome to Jio Savaan------");
		System.out.println("Enter Name of user	:");
		setJioUserName(scanner.next());
		System.out.println("Enter User Id	:");
		setJioUserNo(scanner.nextInt());
		System.out.println("Enter User Passward	:");
		setJioUserPass(scanner.next());
		System.out.println("Enter User Favourite Song	:");
		setJioUserFavSong(scanner.next());
		System.out.println("Enter User Mother tong language	:");
		setJioUserLanguage(scanner.next());
		System.out.println("Enter User Month Pass Ammount	:");
		setJioMonthPass(scanner.nextDouble());
		System.out.println("User rgistration has been completed");
		System.out.println("-----------------------------------");
		
	
	}
	
	public void ShowUserProperties() {
		System.out.println("User Properties :-");
		System.out.println("User ID	:"+getJioUserNo());
	    System.out.println("User Name	:"+getJioUserName());
	    System.out.println("User Password	:"+getJioUserPass());
	    System.out.println("User Language	:"+getJioUserLanguage());
	    System.out.println("User Favourite Song	:"+getJioUserFavSong());
	    System.out.println("User Subscription Ammount	:"+getJioMonthPass());
	}
	
	//here we are writing the array method for showing and accepting multiple user in array
	public void AcceptUserArray() {
		for(int i=0;i<arr.length;i++) {
			arr[i]=new JioSavaan();
			arr[i].AcceptUserProperties();
		}
	}
	public void ShowUserArray(JioSavaan arr[]) {
		for(int i=0;i<arr.length;i++) {
			arr[i].ShowUserProperties();
		}
	}
	//here we are sorting the array by the user subscription ammount from lowest to highest
	public void SortingArrayFromLtoH() {
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i].getJioMonthPass()>arr[j].getJioMonthPass()) {
					JioSavaan j1= arr[i];
					arr[i]=arr[j];
					arr[j]=j1;
				}
			}
		}
		ShowUserArray(arr);
	}
	//here are getters and setters
	public void setJioUserNo(int JUserNo) {
		JioUserNo= JUserNo;
	}
	public int getJioUserNo() {
		return JioUserNo;
	}
	
	public void setJioUserName(String JUserName) {
		JioUserName= JUserName;
	}
	public String getJioUserName() {
		return JioUserName;
	}
	public void setJioUserPass(String JUserPass) {
		JioUserPass= JUserPass;
	}
	public String getJioUserPass() {
		return JioUserPass;
	}
	public void setJioMonthPass(double JUserMonthPass)
	{
		JioMonthPass= JUserMonthPass;
	}
	public double getJioMonthPass()
	{
		return JioMonthPass;
	}
	public void setJioUserFavSong(String JuserFavSong) {
		JioUserFavSong= JuserFavSong;
	}

	public String getJioUserFavSong() {
		return JioUserFavSong;
	}
	public void setJioUserLanguage(String JUserLang) {
		JioUserLanguage= JUserLang;
	}
	public String getJioUserLanguage() {
		return JioUserLanguage;
	}
}
