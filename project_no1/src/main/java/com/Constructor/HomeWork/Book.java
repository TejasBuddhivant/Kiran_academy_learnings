package com.Constructor.HomeWork;

public class Book {
String title;
String Author;
int Price;
public String getTitle() {
	return title;
}
public void setTitle(String title) {
	this.title = title;
}
public String getAuthor() {
	return Author;
}
public void setAuthor(String author) {
	Author = author;
}
public int isPrice() {
	return Price;
}
public void setPrice(int price) {
	Price = price;
}
public Book() {
	
}
public Book(String Btitle, String Bauthor) {
	setTitle(Btitle);
	setAuthor(Bauthor);
	System.out.println("Book Title is	:"+getTitle());
	System.out.println("Book Author is	:"+getAuthor());
	System.out.println("---------------------------");
}
public Book(int d,String B1title, String B1author) {
	setTitle(B1title);
	setAuthor(B1author);
	setPrice(d);
	System.out.println("Book Title is	:"+getTitle());
	System.out.println("Book Author is	:"+getAuthor());
	System.out.println("Book Price is	:"+isPrice());
}
}
