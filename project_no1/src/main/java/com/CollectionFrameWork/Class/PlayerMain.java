package com.CollectionFrameWork.Class;

import java.util.Scanner;

public class PlayerMain {
	
	public void Addlist() {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter How Many Player You want to add");
		Player p1= new Player();
		p1.AddingINArraylist(sc.nextInt());
		SelectOperation();
	}
	public void SelectOperation() {
		Scanner sc= new Scanner(System.in);
		Player p1= new Player();
		System.out.println("Choose Operations");
		System.out.println("1 for finding Player");
		System.out.println("2 for Deleting Player");
		System.out.println("3 for Sorting the table by Age in Acending order");
		System.out.println("4 for Sorting the table by Age in Descending order");
		System.out.println("5 for Sorting the table by name");
		System.out.println("6 for Just Showing the Table");
		System.out.println("7 for exit");
		int key= sc.nextInt();
		switch(key) {
		case 1:
			System.out.println("Enter name of Player");
			String name=sc.next();
			p1.Find_Player(name); break;
		case 2:
			System.out.println("Enter name of Player");
			String plname=sc.next();
			p1.Delete_Record(plname);
			break;
		case 3:
			p1.SortByAge();
            break;
		case 4:
			p1.SortByAgeDes();
			break;
		case 5:
			p1.SortByName();
			break;
		case 6:
			p1.ShowArraylist();
			break;
		case 7:
			break;
		default :
			System.out.println("Error");
		}
		
	}
public static void main(String[] args) {
	PlayerMain o1= new PlayerMain();
	o1.SelectOperation();
}
}
