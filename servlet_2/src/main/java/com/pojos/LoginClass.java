package com.pojos;

public class LoginClass {
    private String UserName;
    private String PassWord;

    public LoginClass(String passWord, String userName) {
        PassWord = passWord;
        UserName = userName;
    }

    @Override
    public String toString() {
        return "LoginClass{" +
                "PassWord='" + PassWord + '\'' +
                ", UserName='" + UserName + '\'' +
                '}';
    }

    public String getPassWord() {
        return PassWord;
    }

    public void setPassWord(String passWord) {
        PassWord = passWord;
    }

    public String getUserName() {
        return UserName;
    }

    public void setUserName(String userName) {
        UserName = userName;
    }
}
