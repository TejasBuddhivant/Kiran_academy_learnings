package com.ContryDaoRevision;

public interface CountryInterfaceDao {
    void insertCountry(Country c);

    void showAllCountry();

    void searchCountry(int id);

    void updateCountry(int id, String name);

    void deleteCountry(int id);
}
