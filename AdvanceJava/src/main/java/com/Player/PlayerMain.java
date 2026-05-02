package com.Player;

import java.util.Scanner;

public class PlayerMain extends PlayerInfo {
    public Scanner sc= new Scanner(System.in);
    public MethodsOfPMS M1=new MethodsOfPMS();
    public void OptionsForAdmin(){

        System.out.println("WELCOME TO SPORTS GROUP");
        System.out.println("Enter Admin Password");
        int pass=sc.nextInt();
        if(pass==1234) {
            System.out.println("Enter 1 for Adding new Player");
            System.out.println("Enter 2 for Delete the Player");
            System.out.println("Enter 3 for Update the Existing Player");
            System.out.println("Enter 4 for Showing the Records");
            int key = sc.nextInt();
            switch (key) {
                case 1:
                    M1.AddPlayers();
                    break;
                case 2:
                    M1.DeletePlayer();
                    break;
                case 3:
                    M1.UpdateStudentRecord();
                    break;
                case 4:
                    M1.ShowRecords();
                    break;
                default:
                    System.out.println("error");
            }
        }
        else {
            System.out.println("Wrong Password");
        }
    }
    public void OptionForPlayer(){
        System.out.println("WELCOME TO SPORTS GROUP");
        M1.ShowRecords();
    }
    public static void main(String[] args) {

        PlayerMain p= new PlayerMain();
        System.out.println("WELCOME TO SPORTS GROUP");
        System.out.println("Are you Player or Admin");
        System.out.println("Enter 1 for player");
        System.out.println("Enter 2 for Admin");
        int option=p.sc.nextInt();
        if(option==1)
            p.OptionForPlayer();
        else if(option==2)
            p.OptionsForAdmin();
        else
            System.out.println("error");

    }
}