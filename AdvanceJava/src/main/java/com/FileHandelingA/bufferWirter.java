package com.FileHandelingA;

import java.io.*;

public class bufferWirter
            {
                public static void main(String[] args) {
                    bufferWirter b=new bufferWirter();
//                    b.writefunction();
                      b.FileReder();
                }

                public void writefunction(){
                    String FilePath="T:\\the kiran Academy\\AdvanceJava\\src\\main\\java\\com\\FileHandelingA\\TestNew\\";
                    String FileName="Test1.txt";

                    File file = new File(FilePath+FileName);
                    try{
                        file.createNewFile();
                        FileWriter fileWriter =new FileWriter(file,true);
                        fileWriter.write("Hello World");
                        BufferedWriter bufferwirter = new BufferedWriter(fileWriter);

                        bufferwirter.newLine();
                        bufferwirter.write("I am tejas");
                        bufferwirter.flush();
                        bufferwirter.close();
                        System.out.println("File writed successfully");

                    }
                    catch ( Exception e){
                        System.out.println(e);
                    }
            }

            public void FileReder(){
                    try{
                        String FilePath="T:\\the kiran Academy\\AdvanceJava\\src\\main\\java\\com\\FileHandelingA\\TestNew\\";
                        String FileName="Test1.txt";

                        File file = new File(FilePath+FileName);
                        //this is how you can read the file and print the file info in the terminal
                        FileReader filerd= new FileReader(file);
                        int ch= filerd.read();

//                        while(ch!=-1){
//                            System.out.print((char)(ch));
//                            ch=filerd.read();
//                        }

                        // This is called Buffered Reader this is same as File reader but it can return whole line not just character like file reader
                        BufferedReader bufferreder = new BufferedReader(filerd);
                        String Str= bufferreder.readLine();
                        while(Str!=null){
                            System.out.println(Str);
                            Str= bufferreder.readLine();
                        }
                    }
                    catch (Exception e){
                        System.out.println(e);
                    }
            }
}
