package com.dao;

import com.pojo.Login;

public interface LoginDAO {
	public boolean addLogin(Login login);	
	public boolean checkLogin(Login login);
}
