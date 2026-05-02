package com;

import com.DatabaseConn.DBConfig;
import com.VotingService.VotingServicePerson;
public class Main {
    public static void main(String[] args) {
        VotingServicePerson v1=new VotingServicePerson();
        v1.ExploreMenu();
        DBConfig.CloseConn();
    }
}