package com.Inheritance;

public class Gold extends Metal {
	private String Gio_location;
	
	public Gold() {
		
	}
	public Gold(String GioLoc,String name,String color,int BoilingPoint,int MeltingPoint) {
		setGio_location(GioLoc);
		setName(name);
		setColor(color);
		setBoiling_point(BoilingPoint);
		setMelting_point(MeltingPoint);
		ShowGoldproperties();
		
	}
	public void AcceptGold_properties() {
		System.out.println("enter name of metal");
		setName(sc.next());
		System.out.println("enter color of metal");
		setColor(sc.next());
		System.out.println("enter boiling point of metal");
		setBoiling_point(sc.nextInt());
		System.out.println("enter melting point of metal");
		setMelting_point(sc.nextInt());
		System.out.println("enter Gio Location");
		setGio_location(sc.next());
	}

	public void ShowGoldproperties() {
		System.out.println("Metal Properties");
		System.out.println("Name	" + getName());
		System.out.println("Color	" + getColor());
		System.out.println("Boiling Point	" + getBoiling_point());
		System.out.println("Melting Point	" + getMelting_point());
		System.out.println("Gio Location 	" + getGio_location());
	}
	public void UseOfGold() {
		System.out.println("ornaments , procceser, P.C.B., Electronic components etc.");
	}

	public String getGio_location() {
		return Gio_location;
	}
	public void setGio_location(String gio_location) {
		Gio_location = gio_location;
	}
}
