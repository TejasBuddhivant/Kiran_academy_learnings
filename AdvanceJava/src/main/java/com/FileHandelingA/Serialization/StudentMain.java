package com.FileHandelingA.Serialization;

import java.io.*;

public class StudentMain {
   static String path = "T:\\the kiran Academy\\AdvanceJava\\src\\main\\java\\com\\FileHandelingA\\Serialization\\StudentData.txt";


    public static void SerializeData(Student student){
        try{
            FileOutputStream outputStram= new FileOutputStream(path);
            ObjectOutputStream objstr=new ObjectOutputStream(outputStram);
            objstr.writeObject(student);
            System.out.println("Object has saved");
            objstr.flush();
            objstr.close();
        }
        catch (FileNotFoundException e){
            System.out.println("FIle not found");
        }
        catch (IOException e){
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        Student student = new Student(12,"Tejas");
        StudentMain.SerializeData(student);
        Student student1=StudentMain.DeSerializeData();
        System.out.println(student1);
    }

//Deserialization

    public static Student DeSerializeData(){
        Student student=null;
        try{
            FileInputStream InputStream= new FileInputStream(path);
            ObjectInputStream objstr=new ObjectInputStream(InputStream);
            student= (Student)objstr.readObject();
            objstr.close();
            System.out.println("Object has Retrived");
        }
        catch (FileNotFoundException e){
            System.out.println("FIle not found");
        }
        catch(NotSerializableException e){
            System.out.println(e);
        }
        catch (ClassNotFoundException e){
            System.out.println(e);
        }
        catch (IOException e){
            System.out.println(e);
        }
        return student;
    }
}
