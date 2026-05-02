package com.Player;

import java.sql.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MethodsOfPMS extends PlayerInfo{
    private String DriverClassString="com.mysql.cj.jdbc.Driver";
    private String DatabaseURL="jdbc:mysql://localhost:3306/Tejas_db";
    private String DatabaseUserName="root";
    private String DatabaseUserPassword="Reva";
    private Connection conn=null;
    private ResultSet res=null;
    private PreparedStatement prepState=null;
    private Statement statement =null;
    Scanner sc=new Scanner(System.in);
    private void DoConnection(){
        try {
        Class.forName(DriverClassString);
        conn= DriverManager.getConnection(DatabaseURL,DatabaseUserName,DatabaseUserPassword);
            System.out.println("Connection Build Successful");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void CloseConnection(){
        try {
            if (conn != null) {
                conn.close();
                conn = null;
                System.out.println("Connection is closed");
            }
            if(res != null){
                res.close();
                res=null;
                System.out.println("ResultSet is closed");
            }
            if(prepState!=null){
                prepState.close();
                prepState=null;
                System.out.println("Prepared Statement is closed");
            }
            if (statement !=null){
                statement.close();
                statement =null;
                System.out.println("Statement  is closed");

            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void AddDataInDatabase(ArrayList<PlayerInfo> Player){
        String Query="insert into player(player_no, player_age, weight, player_name, player_game) values(?,?,?,?,?)";
            int rowEffect=0;
        try{
        DoConnection();
        prepState=conn.prepareStatement(Query);
        for(PlayerInfo e:Player){
            prepState.setInt(1,e.getPlayerNo());
            prepState.setInt(2,e.getPlayerAge());
            prepState.setInt(3,e.getWight());
            prepState.setString(4,e.getPlayerName());
            prepState.setString(5,e.getPlayerGame());
        rowEffect=prepState.executeUpdate();
        }
            System.out.println("Rows Effected "+rowEffect);
            System.out.println("Data Inserted successful");
            ShowRecords();
        CloseConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void DeletePlayer(){
        System.out.println("Enter Player Id For deleting the record");
        int playerID=sc.nextInt();
        if(playerID!=0) {
            String Query = "delete from player where player_no=?";
            int rowsEffected = 0;
            try {
                DoConnection();
                prepState = conn.prepareStatement(Query);
                prepState.setInt(1, playerID);
                prepState.executeUpdate();
                System.out.println("Player Deleted Successfully");
                ShowRecords();
                CloseConnection();
            } catch (SQLException e) {
                System.out.println(e);
            }
        }
        else {
            System.out.println("0 is not acceptable");
        }
    }

    public void UpdateStudentRecord(){
        System.out.println("Enter Player Id For Updating the record");
        int playerID=sc.nextInt();
            int rowsEffected = 0;
        if(playerID!=0) {

            try {
                DoConnection();
                System.out.println("Enter 1 for Player Age");
                System.out.println("Enter 2 for Player Wight");
                System.out.println("Enter 3 for Player Name");
                System.out.println("Enter 4 for Player Game Name");
                int key = sc.nextInt();
                switch (key) {
                    case 1: {
                        System.out.println("Enter Age for updation");
                        int NewAge = sc.nextInt();
                        prepState = conn.prepareStatement("update player set player_age=? where player_no=" + playerID);
                        prepState.setInt(1, NewAge);
                        rowsEffected = prepState.executeUpdate();
                        break;
                    }
                    case 2: {
                            System.out.println("Enter Wight for updation");
                            int NewWight = sc.nextInt();
                            prepState = conn.prepareStatement("update player set weight=? where player_no=" + playerID);
                            prepState.setInt(1, NewWight);
                            rowsEffected = prepState.executeUpdate();
                            break;
                    }
                    case 3: {
                        sc.nextLine();
                        System.out.println("Enter Player Name for updation");
                        String NewName = sc.nextLine();
                        prepState = conn.prepareStatement("update player set player_name=? where player_no=" + playerID);
                        prepState.setString(1, NewName);
                        rowsEffected = prepState.executeUpdate();
                        break;
                    }
                    case 4: {
                        sc.nextLine();
                        System.out.println("Enter Player Game Name for updation");
                        String NewGameName = sc.nextLine();
                        prepState = conn.prepareStatement("update player set player_game=? where player_no=" + playerID);
                        prepState.setString(1, NewGameName);
                        rowsEffected = prepState.executeUpdate();
                        break;
                    }
                    default:
                        System.out.println("Wrong Input");
                }
                ShowRecords();
                    CloseConnection();
                    System.out.println("Rows effected :" + rowsEffected);
            } catch (SQLException e) {
                System.out.println(e);
            }
        }
        else {
            System.out.println("0 is not acceptable");
        }
    }

   public void ShowRecords(){
        try {
            System.out.println("-------------------------------------------------------------------");
            System.out.println("----------------------SHOW RECORDS OF PLAYERS----------------------");
            System.out.println("Enter 1 for Showing Particular Player Record\n And 2 for All records");
            int no = sc.nextInt();
            if (no == 2) {
                try {
                    DoConnection();
                    statement = conn.createStatement();
                    res = statement.executeQuery("select * from player");
                    System.out.println("+-----------+------------+--------+-------------+-------------+");
                    System.out.println("| player_no | player_age | weight | player_name | player_game |");
                    System.out.println("+-----------+------------+--------+-------------+-------------+");
                    while (res.next()) {
                        System.out.print("|\t\t" + res.getInt(1));
                        System.out.print("\t|" + res.getInt(2));
                        System.out.print("\t\t\t |" + res.getInt(3));
                        System.out.print("\t  |" + res.getString(4));
                        System.out.println("\t\t|" + res.getString(5));
                    }
                    System.out.println("+-----------+------------+--------+-------------+-------------+");
                    CloseConnection();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            } else if (no == 1) {
                try {
                    System.out.println("Enter Player Id no");
                    int Id = sc.nextInt();
                    DoConnection();
                    prepState = conn.prepareStatement("select * from player where player_no=?");
                    prepState.setInt(1, Id);
                    res = prepState.executeQuery();
                    System.out.println("+-----------+------------+--------+-------------+-------------+");
                    System.out.println("| player_no | player_age | weight | player_name | player_game |");
                    System.out.println("+-----------+------------+--------+-------------+-------------+");
                    while (res.next()) {
                        System.out.print("|\t\t" + res.getInt(1));
                        System.out.print("\t|" + res.getInt(2));
                        System.out.print("\t\t\t |" + res.getInt(3));
                        System.out.print("\t  |" + res.getString(4));
                        System.out.println("\t\t|" + res.getString(5));
                    }
                    System.out.println("+-----------+------------+--------+-------------+-------------+");
                    CloseConnection();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            } else {
                System.out.println("Error wrong number");
                System.out.println("Enter Again");
                ShowRecords();
            }
        } catch (InputMismatchException e) {
            System.out.println(e);
            System.out.println("Enter Again");
            sc.nextLine();
            ShowRecords();
        }
   }

    public void AddPlayers(){
        System.out.println("Enter How many player you want to add");
        int no=sc.nextInt();
        if (no>0 && no<=100){
            ArrayList<PlayerInfo> Player=new ArrayList<>();
            for (int i=0;i<no;i++){
                Player.add(AcceptPlayer());
            }
            AddDataInDatabase(Player);
        }
    }
}
