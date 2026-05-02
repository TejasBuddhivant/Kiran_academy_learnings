package com.FileHandelingA;

import java.io.File;
import java.io.IOException;

public class CreatingNewFile {
    public static void main(String[] args) {

        String FilePath="T:\\the kiran Academy\\AdvanceJava\\src\\main\\java\\com\\FileHandelingA\\TestNew\\";
        String FileName="Test1.txt";
        File ab = new File(FilePath+FileName);

        try{
            ab.createNewFile();
            System.out.println("File Created successfully");
            System.out.println("FIle Directory Is there or not : "+ab.isDirectory());
            System.out.println("FIle Denoted by pathname : "+ab.isFile());
            System.out.println("Shows the file size in bytes : "+ab.length());
            System.out.println("Shows File Path :"+ab.getPath());
            System.out.println("Returns the absolute form of this abstract pathname :"+ab.getAbsoluteFile());
            System.out.println("Shows the file name :"+ab.getName());
            System.out.println("It check the file is already exist or not by that name : "+ab.exists());
            System.out.println("Check the file is hidden or not :"+ab.isHidden());


        }
        catch (IOException e){
            System.out.println("File not created"+e);
        }
    }
}
