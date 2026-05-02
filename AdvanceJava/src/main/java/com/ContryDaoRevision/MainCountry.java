package com.ContryDaoRevision;

public class MainCountry {
    public static void main(String[] args) {

        Country c = new Country();

        CountryInterfaceDao dao = new CountryDAO();

        c.accept();
        dao.insertCountry(c);

        dao.showAllCountry();
    }
}
