package com.FileHandelingA;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FileWriting {

    public static void main(String[] args) {
        String FilePath="T:\\the kiran Academy\\AdvanceJava\\src\\main\\java\\com\\FileHandelingA\\TestNew\\";
        String FileName="Test2.txt";
        File ab = new File(FilePath+FileName);
        List<String> list= Arrays.asList("Tejas","Kunal","SOma");
        try{
        FileWriter filewrite= new FileWriter(ab, true);
        String data= " Tejas is Best.";
            PrintWriter printwirte= new PrintWriter(ab);

//        filewrite.write(list.stream().collect(Collectors.toCollection(String::toString)));
//        for(int x=0;x<list.size();x++) {
//            filewrite.write(list.get(x));
//            System.out.println("File Writing is done");
//        }
            for (int i=0;i<5;i++){
            filewrite.write(data);

            }
            filewrite.write("I am the best \n my Name is Tejas");
            filewrite.flush();
            filewrite.close();
        }
        catch (IOException e){
            System.out.println("File not created"+e);
        }
    }
}
