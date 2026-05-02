package com.CollectionFrameWork.Class;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;

public class Player extends PlayerMain implements Comparable<Player>{
	private String Pname;
	private String Ptype;
	private int Page;
	private long PmobNo;
	Scanner sc= new Scanner(System.in);
 ArrayList<Player> PlayerList = new ArrayList<>();
 
 
// Deleting the record
 public void Delete_Record(String Name) {
	 ListIterator<Player> it= PlayerList.listIterator();
	 while(it.hasNext()) {
		 Player playerx= it.next();
		 if(playerx.getPname().equalsIgnoreCase(Name)) {
			 System.out.println("Player Found");
			 PlayerList.remove(playerx);
//			 Collections.replaceAll(PlayerList, playerx, 0);
			 System.out.println("Player Has Deleted Successfully");
			 ShowArraylist();
		 }
		 else {
			 System.out.println("Player Not Found !!!");			 
		 }
	 }
 }
 
// Finding the Player Recorde
 public void Find_Player(String Name) {
	 ListIterator<Player> it= PlayerList.listIterator();
	 while(it.hasNext()) {
		 Player playerx= it.next();
		 if(playerx.getPname().equalsIgnoreCase(Name)) {
			 System.out.println("Player Found");
			 System.out.println(playerx.toString());
		 }
		 else {
			 System.out.println("Player Not Found !!!");
		 }
		 SelectOperation();
	 }
 }
 
 
 public void AddingINArraylist(int NoOfPlayer) {
	 for(int i=0;i<NoOfPlayer;i++) {
		 Player o=new Player();
		 o.AcceptDetails();
		 PlayerList.add(o);
	 }
	 System.out.println("Player Added Successfully");
 }
 public void AcceptDetails() {
	 System.out.println("Enter Player Information");
	 System.out.println("------------------------");
	 System.out.println("Enter Name");
	 String Name=sc.next();
	 setPname(Name);
	 System.out.println("Enter Age");
	 setPage(sc.nextInt());
	 System.out.println("Enter Player Type");
	 String playerType=sc.next();
	 setPtype(playerType); 
	 System.out.println("Enter Player Mobile no");
	 setPmobNo(sc.nextLong());
 }
 
 public void ShowArraylist() {
   ListIterator<Player> it= PlayerList.listIterator();
   while(it.hasNext()) {
	   Player a1= it.next();
	  
	   System.out.println(a1.toString());
   }
	
   System.out.println("---------------------------------");
   SelectOperation();
 }
 
// sort by age using inbuild functions
// in accending order
 public void SortByAge() {
	Collections.sort(PlayerList,new SortCollection());
//	System.out.println(PlayerList);
	ShowArraylist();
 }
 
 
// By Disending order
 public void SortByAgeDes() {
	Collections.sort(PlayerList,Collections.reverseOrder(new SortCollection()));
//	System.out.println(PlayerList);
	ShowArraylist();
 }
 
 
// Sort by PlayerName in Asending Order
 public void SortByName() {
	 Collections.sort(PlayerList);
	 ShowArraylist();
 }
 
 
 public int compareTo(Player p)
 {
     return getPname().compareTo(p.getPname());
 }
// Getter Setter And Constructor
 
 public Player() {
}
 public String getPname() {
	return Pname;
 }
 public void setPname(String pname) {
	Pname = pname;
 }
 public String getPtype() {
	return Ptype;
 }
 public void setPtype(String ptype) {
	Ptype = ptype;
 }
 public int getPage() {
	return Page;
 }
 public void setPage(int page) {
	Page = page;
 }
 public long getPmobNo() {
	return PmobNo;
 }
 public void setPmobNo(long pmobNo) {
	PmobNo = pmobNo;
 }
 @Override
 public String toString() {
	return "Player Details [Player Name :" + Pname + ", Player type:" + Ptype + ", Player Age:" + Page + ", Player MobNo:" + PmobNo + "]";
 }
}
