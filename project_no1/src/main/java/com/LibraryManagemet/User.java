package com.LibraryManagemet;

import java.util.ArrayList;

public interface User {
ArrayList<User> UserList= new ArrayList<User>();
void UserInfoList();
void ShowDetailsUser();
void AcceptUserDetails();
void FindUser(String Uname);
void DeleteUser(String Uname);
}
