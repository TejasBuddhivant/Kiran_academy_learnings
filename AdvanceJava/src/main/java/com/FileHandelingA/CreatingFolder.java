package com.FileHandelingA;

import java.io.File;

public class CreatingFolder {

    public static void main(String[] args) {
        File folder= new File("T:\\the kiran Academy\\AdvanceJava\\src\\main\\java\\com\\FileHandelingA\\TestNew");
        folder.mkdir();
        System.out.println("Folder is created");
    }
}
