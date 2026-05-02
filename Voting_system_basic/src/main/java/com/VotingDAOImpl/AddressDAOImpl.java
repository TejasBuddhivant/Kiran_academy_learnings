package com.VotingDAOImpl;

import com.DatabaseConn.DBConfig;
import com.Entity.Address;
import com.Entity.Person;
import com.VotingDAO.AddressDAO;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class AddressDAOImpl implements AddressDAO {

    @Override
    public void AddAddress(Address address) {
        try{
            Session session= DBConfig.getSession();
            Transaction transaction=session.beginTransaction();
            session.persist(address);
            System.out.println("Data Inserteted Successfully.");
            transaction.commit();
            session.close();
        }catch (Exception e){
            System.out.println("Data Not Inserteted. Cannot Assign Similar voterID" +e);
        }
    }

    @Override
    public int DeleteAddress(Address address) {
        Session session= DBConfig.getSession();
        Transaction transaction=session.beginTransaction();
        session.remove(address);
        Address newvoter = session.getReference(Address.class,address);
        transaction.commit();
        session.close();
        if (newvoter!=null){
            return 1;
        }
        else {
            return 0;
        }
    }

    @Override
    public int UpdateAddress(Address address) {
        Session session= DBConfig.getSession();
        Transaction transaction=session.beginTransaction();
        session.merge(address);
        Address newvoter = session.getReference(Address.class,address);
        transaction.commit();
        session.close();
        if (newvoter!=null){
            return 1;
        }
        else {
            return 0;
        }
    }

    @Override
    public void ShowAllVoters() {
        Session session=DBConfig.getSession();
//        Transaction transaction=session.beginTransaction();
        List<Person> emplist=session.createQuery("from Person").list();

        emplist.stream().forEach(Person -> System.out.println(Person));
//        transaction.commit();
        session.close();
    }
}
