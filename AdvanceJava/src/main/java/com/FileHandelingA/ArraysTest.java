package com.FileHandelingA;

import java.io.File;
import java.io.IOException;

public class ArraysTest {
    public void getarray()
    {
        for(int i=0;i<5;i++){

        }
    }
    public static void main(String[] args) {
        String FilePath="T:\\the kiran Academy\\AdvanceJava\\src\\main\\java\\com\\FileHandelingA\\TestNew\\";
        String FileName="Test.txt";
        File file= new File(FilePath+FileName);
        int arry[]= new int[5];
        try{
        file.createNewFile();

        }
        catch (IOException e){
            System.err.println(e);
        }
    }
}
