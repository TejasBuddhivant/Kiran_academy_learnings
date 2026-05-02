package com.ContryDaoRevision;

import java.util.Scanner;

public class Country {
    private int id;
    private String name;
    private String capital;
    private String language;
    private String currency;
    private double population;
    private int noOfState;

    Scanner sc = new Scanner(System.in);

    // Non Parameterized Constructor
    public Country() {

    }

    // Parameterized Constructor
    public Country(int id, String name, String capital, String language,
                   String currency, double population, int noOfState) {

        this.id = id;
        this.name = name;
        this.capital = capital;
        this.language = language;
        this.currency = currency;
        this.population = population;
        this.noOfState = noOfState;
    }

    // Getter and Setter Methods (Encapsulation)

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCapital() {
        return capital;
    }

    public void setCapital(String capital) {
        this.capital = capital;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getPopulation() {
        return population;
    }

    public void setPopulation(double population) {
        this.population = population;
    }

    public int getNoOfState() {
        return noOfState;
    }

    public void setNoOfState(int noOfState) {
        this.noOfState = noOfState;
    }

    // Accept Method
    public void accept() {
        System.out.println("Enter Country Name:");
        name = sc.next();

        System.out.println("Enter Capital:");
        capital = sc.next();

        System.out.println("Enter Language:");
        language = sc.next();

        System.out.println("Enter Currency:");
        currency = sc.next();

        System.out.println("Enter Population:");
        population = sc.nextDouble();

        System.out.println("Enter No of States:");
        noOfState = sc.nextInt();
    }

    // Show Method
    public void show() {
        System.out.println(this);
    }

    // toString Method Override
    @Override
    public String toString() {
        return "Country [Name=" + name +
                ", Capital=" + capital +
                ", Language=" + language +
                ", Currency=" + currency +
                ", Population=" + population +
                ", No Of State=" + noOfState + "]";
    }
}
