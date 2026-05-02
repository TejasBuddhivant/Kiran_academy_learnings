package com.HashMapsStoringInDB;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.util.Properties;

public class HashMapInFile {
    public void FilewritingInFie(){
        Properties files=new Properties();
        try {
            FileWriter NewFile=new FileWriter("EmployeesList.properties");
            

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
