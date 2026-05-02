package com.LibraryManagemet;

public class Librarian extends Book implements User{
private final String LibrarianName="tejas";
private final int Passward=1234;
public boolean LibrarianAuth(String Username,int Pass) {
	if(Username.equals(this.LibrarianName)&&Pass==this.Passward) {
		System.out.println("Authorised");
		return true;
	}
	else if(Username.equals(this.LibrarianName) && Pass!=this.Passward) {
		System.out.println("Passward is incorrect");
		return false;
	}
	else if(Username!=this.LibrarianName) {
		System.out.println("UserName is incorrect");
		return false;
	}
	else {
		System.out.println("Dennied");
		return false;
	}
}
public void IssueNewBook(int BookNo) {
	for(Book b1:Booklist) {
		if(b1.getBookNumber()==BookNo) {
			if(b1.getBookTempOwner()!=null) {
			   System.out.println("Book are not available !!!");
			   System.out.println("Book issued to");
			   b1.ShowDetails();
			}
			else {
				System.out.println("Enter Person Name");
				b1.setBookTempOwner(sc.nextLine());
			}
		}
		else {
			System.out.println("Book not found !!!");
		}
	}
}

public void FindBook(int BookNo) {
	for(Book b1:Booklist) {
		if(b1.getBookNumber()==BookNo) {
			System.out.println("Book Found !!!");
			b1.ShowDetails();
		}
		else {
			System.out.println("Book Not Found");
		}
	}
}

//----------------------------User Functions---------
private String UserName;
public void AcceptUserInfo() {
	System.out.println("Enter User Name");
	
	
}

@Override
	public void AcceptUserDetails() {
		
		
	}
@Override
public void UserInfoList() {
	// TODO Auto-generated method stub
	
}
@Override
public void ShowDetailsUser() {
	// TODO Auto-generated method stub
	
}
@Override
public void FindUser(String Uname) {
	// TODO Auto-generated method stub
	
}
@Override
public void DeleteUser(String Uname) {
	// TODO Auto-generated method stub
	
}


}
