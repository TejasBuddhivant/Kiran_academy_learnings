package com.FileHandelingA.HomeWork;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Scanner;

public class QuestionNo1 {

    public void CreateDirectorys(String Name) {
        String path = "T:\\the kiran Academy\\AdvanceJava\\src\\main\\java\\com\\FileHandelingA\\HomeWork\\";
        File file = new File(path + Name);
        file.mkdir();
        System.out.println("Folder Is created Successfully");
    }

    public void CreateNewFile(String FolderName) {
        String path = "T:\\the kiran Academy\\AdvanceJava\\src\\main\\java\\com\\FileHandelingA\\HomeWork\\";
        Scanner sc = new Scanner(System.in);
        System.out.println("How many file you want to create");
        int no = sc.nextInt();
        for (int i = 0; i < no; i++) {

            System.out.println("Enter File name");
            String filename = sc.next();
            try {
                File file = new File(path + FolderName + "\\" + filename);
                file.createNewFile();
                System.out.println("File is Created");
                EnterDataInfile(FolderName, filename);
            } catch (IOException e) {
                System.out.println(e);
            }
        }

    }

    public void EnterDataInfile(String FolderName, String FileName) {
        String path = "T:\\the kiran Academy\\AdvanceJava\\src\\main\\java\\com\\FileHandelingA\\HomeWork\\";
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Enter the Data ");
            String Data = sc.nextLine();
            File file = new File(path + FolderName + "\\" + FileName);
            FileWriter FileWrite = new FileWriter(file);
            FileWrite.write(Data);
            FileWrite.flush();
            FileWrite.close();
        } catch (IOException e) {
            System.out.println(e);
        }
    }

    public void EnterDataInMultipleFiles(String FolderName) {
        String path = "T:\\the kiran Academy\\AdvanceJava\\src\\main\\java\\com\\FileHandelingA\\HomeWork\\";
        Scanner sc = new Scanner(System.in);
        try {
            File file = new File(path + FolderName);
            System.out.println("Enter File name you want to add the data");
            String fileName = sc.next();
            EnterDataInfile(FolderName, fileName);
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void CopyAndPaste(String FirstFolderName, String SecondFolderName, String FileName) {
        String path = "T:\\the kiran Academy\\AdvanceJava\\src\\main\\java\\com\\FileHandelingA\\HomeWork\\";
        try {
            String sourceFile = path + FirstFolderName + "\\" + FileName;
            String destinationFile = path + SecondFolderName + "\\" + FileName;
            Scanner sc = new Scanner(System.in);
            System.out.println("1 for copy \n 2 for move");
            int key = sc.nextInt();
            switch (key) {
                case 1:
                    Files.copy(Path.of(sourceFile), Path.of(destinationFile), StandardCopyOption.REPLACE_EXISTING);
                    System.out.println("Files Copy Successfully");
                    break;
                case 2:
                    Files.move(Path.of(sourceFile), Path.of(destinationFile), StandardCopyOption.REPLACE_EXISTING);

                    System.out.println("Files Moved Successfully");
                    break;
                default:
                    System.out.println("Error");
            }
        } catch (Exception e) {
            System.out.println(e);
        }

    }

    public static void main(String[] args) {
//        QuestionNo1 Q1 = new QuestionNo1();
//        System.out.println("Enter Folder name you want to create");
//        String name= sc.next();
//        Q1.CreateDirectorys(name);
//        Q1.CreateNewFile(name);
//        System.out.println("files created succesfully");
//       Q1.EnterDataForMultipleFiles(name);
        Scanner sc = new Scanner(System.in);
        QuestionNo1 Q2 = new QuestionNo1();
        System.out.println("Enter Folder name :");
        String FolderName = sc.next();
        System.out.println("Enter File Name");
        String FileName = sc.next();
        System.out.println("Enter folder name which you want to paste this file");
        String Destination = sc.next();
//        Q2.CreateDirectorys(FolderName);
        Q2.CopyAndPaste(FolderName, Destination, FileName);
    }
}
