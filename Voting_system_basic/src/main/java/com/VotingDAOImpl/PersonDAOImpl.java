package com.VotingDAOImpl;

import com.DatabaseConn.DBConfig;
import com.Entity.Address;
import com.Entity.Person;
import com.VotingDAO.PersonDAO;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class PersonDAOImpl implements PersonDAO {

    @Override
    public void AddPerson(Person person) {

try{
    Session session= DBConfig.getSession();
    Transaction transaction=session.beginTransaction();
    session.persist(person);
    System.out.println("Data Inserteted Successfully.");

        transaction.commit();
        session.close();
}catch (Exception e){
    System.out.println("Data Not Inserteted. Cannot Assign Similar voterID" +e);
}
    }

    @Override
    public int DeletePerson(Person person) {
        Session session= DBConfig.getSession();
        Transaction transaction=session.beginTransaction();
        session.remove(person);
        Person voter = session.getReference(Person.class,person);
        transaction.commit();
        session.close();
        if (voter!=null){
            return 1;
        }
        else {
            return 0;
        }
    }


}
