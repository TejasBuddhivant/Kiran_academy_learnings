package com.Logic;

import java.util.Scanner;

public class HotelBMS {
	  public static final String RestaurantName="Spice Hub";
	    public static final double GstRate=5.00;
	    private int itemId;
	    private  String itemName;
	    private  double Price;
	    private int Quantity;

	// Now we are writing method for accepting the information and storing into the list

	    public void AcceptFoodDetails(){// this method is use to accept the data form user
	        Scanner sc= new Scanner(System.in);
	        try {
	        System.out.println("Enter Item Id :");
	        setItemId(sc.nextInt());
	        System.out.println("Enter Item Name");
	        setItemName(sc.nextLine());
	        System.out.println("Enter Price");
	        setPrice(sc.nextDouble());
	        System.out.println("Enter Quantity");
	        setQuantity(sc.nextInt());
	        }
	        catch(Exception e) {
	        	System.out.println(e);
	        	AcceptFoodDetails();
	        }
	        
	    }

	    public void  ShowBill(){
	        if(getQuantity()>0 && getPrice()>0.00) {
	            double Total = 0;
	            Total = getPrice() * getQuantity();
	            double GstOnBill = Total * GstRate / 100;
	            double FinalBill = Total + GstOnBill;
	            System.out.println("------" + RestaurantName + "------");
	            System.out.println("Restaurant  :" + RestaurantName);
	            System.out.println("Item Name   :" + getItemName());
	            System.out.println("Price       :" + getPrice());
	            System.out.println("Quantity    :" + getQuantity());
	            System.out.println("Total       :" + Total);
	            System.out.println("GST         :" + GstOnBill);
	            System.out.println("Final Bill  :" + FinalBill);
	            System.out.println();
	            System.out.println("----Thank You For Coming ----");
	        }
	        else {
	            System.out.println("Quantity Must be 1 or More \n Price Also be Can't Be zero");
	        }
	    }
	// here we are creating Constructors

	    public HotelBMS() {
	    }
	    public HotelBMS(int Itemid, String ItemName,double ItemPrice, int ItemQuantity){
	        setItemId(Itemid);
	        setItemName(ItemName);
	        setPrice(ItemPrice);
	        setQuantity(ItemQuantity);
	        ShowBill();
	    }
	    

//	    We are created Getters setters

	    public int getQuantity() {
	        return Quantity;
	    }

	    public void setQuantity(int quantity) {
	        Quantity = quantity;
	    }

	    public double getPrice() {
	        return Price;
	    }

	    public void setPrice(double price) {
	        Price = price;
	    }

	    public int getItemId() {
	        return itemId;
	    }

	    public void setItemId(int itemId) {
	        this.itemId = itemId;
	    }

	    public String getItemName() {
	        return itemName;
	    }

	    public void setItemName(String itemName) {
	        this.itemName = itemName;
	    }
}
