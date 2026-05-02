package com.Player;

import java.util.Scanner;

public class PlayerInfo {
    private int PlayerNo;
    private int PlayerAge;
    private int Wight;
    private String PlayerName;
    private String PlayerGame;


    public PlayerInfo AcceptPlayer(){
        Scanner sc= new Scanner(System.in);
        PlayerInfo e= new PlayerInfo();
        System.out.println("Enter player no");
        e.setPlayerNo(sc.nextInt());
        System.out.println("Enter Player Age");
        e.setPlayerAge(sc.nextInt());
        System.out.println("Enter Player Wight");
        e.setWight(sc.nextInt());
        System.out.println("Enter Player Name");
        sc.nextLine();
        e.setPlayerName(sc.nextLine());
        System.out.println("Enter Player Game Name");
        e.setPlayerGame(sc.nextLine());
        return e;
    }
    public int getPlayerAge() {
        return PlayerAge;
    }

    public void setPlayerAge(int playerAge) {
        PlayerAge = playerAge;
    }

    public String getPlayerGame() {
        return PlayerGame;
    }

    public void setPlayerGame(String playerGame) {
        PlayerGame = playerGame;
    }

    public String getPlayerName() {
        return PlayerName;
    }

    public void setPlayerName(String playerName) {
        PlayerName = playerName;
    }

    public int getPlayerNo() {
        return PlayerNo;
    }

    public void setPlayerNo(int playerNo) {
        PlayerNo = playerNo;
    }

    public int getWight() {
        return Wight;
    }

    public void setWight(int wight) {
        Wight = wight;
    }
}
