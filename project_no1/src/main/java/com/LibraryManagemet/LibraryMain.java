package com.LibraryManagemet;

public class LibraryMain {
public static void main(String[] args) {
	Librarian l1=new Librarian();
	l1.AcceptBookArray(2);
	l1.FindBook(23);
	l1.IssueNewBook(23);
	
	l1.ShowBookArraypublic();
}
}
