package com.pojo;

public class Login {
	
	private int login_id;
	private String username;
	private String password;
	private int emp_id;
	
	public Login() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Login(int login_id, String username, String password, int emp_id) {
		super();
		this.login_id = login_id;
		this.username = username;
		this.password = password;
		this.emp_id = emp_id;
	}
	@Override
	public String toString() {
		return "Login [login_id=" + login_id + ", username=" + username + ", password=" + password + ", emp_id="
				+ emp_id + "]";
	}
	public int getLogin_id() {
		return login_id;
	}
	public void setLogin_id(int login_id) {
		this.login_id = login_id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public int getEmp_id() {
		return emp_id;
	}
	public void setEmp_id(int emp_id) {
		this.emp_id = emp_id;
	}
	
	
}
