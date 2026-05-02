package com.LibraryManagemet;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Scanner;

public class Book {
private String BookName;
private String AuthorName;
private int BookNumber;
private double BookPrize;
private String BookTempOwner;
public ArrayList<Book> Booklist = new ArrayList<Book>();
Scanner sc= new Scanner(System.in);
public void ShowDetails() {
	System.out.println("Book Name :"+this.getBookName());
	System.out.println("Author Name:"+this.getAuthorName());
	System.out.println("Prise of Book:"+this.getBookPrize());
	System.out.println("Book No:"+this.getBookNumber());
	System.out.println("Book Temprary Owner :"+this.getBookTempOwner());
}
//----------------Showing the BookArray details--------------
public void ShowBookArraypublic() {
	for(Book k:Booklist) {
		k.ShowDetails();
	}
}
//--------------Accepting the book details---------------
public void AcceptBookArray(int number) {
	for(int i=0;i<number;i++) {
		Book b1= new Book();
		b1.AcceptBookDetails();
		Booklist.add(b1);
	}
}
//-----------------Accept Book Details--------------
public void AcceptBookDetails() {
	System.out.println("Book Name:");
	setBookName(sc.nextLine());
	System.out.println("Book Author Name:");
	setAuthorName(sc.nextLine());
	System.out.println("Book Number");
	setBookNumber(sc.nextInt());
	System.out.println("BookPrize");
	setBookPrize(sc.nextDouble());
}
//-------------Getter Setter methods------------
public String getBookName() {
	return BookName;
}
public void setBookName(String bookName) {
	BookName = bookName;
}
public String getAuthorName() {
	return AuthorName;
}
public void setAuthorName(String authorName) {
	AuthorName = authorName;
}
public int getBookNumber() {
	return BookNumber;
}
public void setBookNumber(int bookNumber) {
	BookNumber = bookNumber;
}
public double getBookPrize() {
	return BookPrize;
}
public void setBookPrize(double bookPrize) {
	BookPrize = bookPrize;
}
public String getBookTempOwner() {
	return BookTempOwner;
}
public void setBookTempOwner(String bookTempOwner) {
	BookTempOwner = bookTempOwner;
}


}
