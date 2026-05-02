package com.Chair;

import com.DaoImplimentaionLearnings.Employee;

import javax.sound.midi.Soundbank;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ChairProp {
    private String ColorOfChair;
    private String Material;
    private double price;
    private double Hieght;
    private double Weight;
    private double size;
    private String Company_Name;

    ArrayList<ChairProp> list=new ArrayList<>();

    //accept and show method
public void ShowDetailsOfChair(ChairProp e){
    System.out.println("Company Name:"+e.getCompany_Name());
    System.out.println("Color of Chair:"+e.getColorOfChair());
    System.out.println("Material of Chair:"+e.getMaterial());
    System.out.println("Price of Chair:"+e.getPrice());
    System.out.println("Height of Chair:"+e.getHieght());
    System.out.println("Size of Chair:"+e.getSize());
    System.out.println("Weight of Chair:"+e.getWeight());
}

public void AcceptDetailsOfChair(){
    Scanner sc= new Scanner(System.in);
    sc.nextLine();
    System.out.println("Enter Company Name:");
    setCompany_Name(sc.nextLine());
    System.out.println("Enter Color of Chair:");
    setColorOfChair(sc.nextLine());
    System.out.println("Enter Material of Chair:");
    setMaterial(sc.nextLine());
    System.out.println("Enter Price of Chair:");
    setPrice(sc.nextDouble());
    System.out.println("Enter Height of Chair:");
    setHieght(sc.nextDouble());
    System.out.println("Enter Size of Chair:");
    setSize(sc.nextDouble());
    System.out.println("Enter Weight of Chair:");
    setWeight(sc.nextDouble());
}


    // getters setters constructor and tostring methods
    public String getColorOfChair() {
        return ColorOfChair;
    }

    public void setColorOfChair(String colorOfChair) {
        ColorOfChair = colorOfChair;
    }

    public String getCompany_Name() {
        return Company_Name;
    }

    public void setCompany_Name(String company_Name) {
        Company_Name = company_Name;
    }

    public String getMaterial() {
        return Material;
    }

    public void setMaterial(String material) {
        Material = material;
    }

    public double getHieght() {
        return Hieght;
    }

    public void setHieght(double hieght) {
        Hieght = hieght;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getSize() {
        return size;
    }

    public void setSize(double size) {
        this.size = size;
    }

    public double getWeight() {
        return Weight;
    }

    public void setWeight(double weight) {
        Weight = weight;
    }

    public ChairProp(String colorOfChair, String company_Name, double hieght, String material, double price, double size, double weight) {

        setColorOfChair(colorOfChair);
        setCompany_Name(company_Name);
        setHieght(hieght);
        setMaterial(material);
        setPrice(price);
        setSize(size);
        setWeight(weight);
        list.add(this);
        PrintListEmployee(list);
    }

    public ChairProp() {
    }

    @Override
    public String toString() {
        return "ChairProp{" +
                "ColorOfChair='" + this.ColorOfChair + '\'' +
                ", Material='" + this.Material + '\'' +
                ", price=" + this.price +
                ", Hieght=" + this.Hieght +
                ", Weight=" + this.Weight +
                ", size=" + this.size +
                ", Company_Name='" + this.Company_Name + '\'' +
                '}';
    }

    public static void PrintListEmployee(ArrayList<ChairProp> list){
        list.forEach(System.out::println);
    }
}
