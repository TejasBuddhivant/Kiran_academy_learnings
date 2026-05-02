package com.EmployeeModel;

public class Admin {
    private String AdUserName;
    private String AdPassword;
    private String AdName;
    private String AdDesignation;
    public Admin(){
        super();
    }

    public Admin(String adDesignation, String adName, String adPassword, String adUserName) {
        AdDesignation = adDesignation;
        AdName = adName;
        AdPassword = adPassword;
        AdUserName = adUserName;
    }

    //To string
    @Override
    public String toString() {
        return "Admin{" +
                "AdDesignation='" + AdDesignation + '\'' +
                ", AdUserName='" + AdUserName + '\'' +
                ", AdPassword='" + AdPassword + '\'' +
                ", AdName='" + AdName + '\'' +
                '}';
    }

    //Getters Setters
    public String getAdDesignation() {
        return AdDesignation;
    }

    public void setAdDesignation(String adDesignation) {
        AdDesignation = adDesignation;
    }

    public String getAdName() {
        return AdName;
    }

    public void setAdName(String adName) {
        AdName = adName;
    }

    public String getAdPassword() {
        return AdPassword;
    }

    public void setAdPassword(String adPassword) {
        AdPassword = adPassword;
    }

    public String getAdUserName() {
        return AdUserName;
    }

    public void setAdUserName(String adUserName) {
        AdUserName = adUserName;
    }
}
