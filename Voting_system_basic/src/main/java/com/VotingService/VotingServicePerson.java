package com.VotingService;

import com.Entity.Address;
import com.Entity.Person;
import com.Entity.VotingCard;
import com.VotingDAO.AddressDAO;
import com.VotingDAO.PersonDAO;
import com.VotingDAOImpl.AddressDAOImpl;
import com.VotingDAOImpl.PersonDAOImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class VotingServicePerson {
    Scanner sc = new Scanner(System.in);
    AddressDAO AddressDAO=new AddressDAOImpl();
    PersonDAO personDAO=new PersonDAOImpl();
    private String RandomNumberGenerator(){
        int random = (int) (Math.random() * 99999) + 1;
        return String.valueOf(random);
    }
    private List<Person> AddNewVoter(){
        List<Person> list = new ArrayList<>();
        System.out.println("How many voters do you want to add");
        int votercount=sc.nextInt();
        for (int i = 0; i < votercount; i++) {
            Person person = new Person();
            VotingCard votingCard = new VotingCard();
            Address address = new Address();
            System.out.println("Enter Name of Voter No:"+i);
//            sc.nextLine();
            String Name = sc.nextLine();
            System.out.println("Enter Age of Voter No:"+i);
            int Age = sc.nextInt();
            System.out.println("Enter Adhar Card No for Voter No:"+i);
            String AdharCard = sc.next();
            System.out.println("Enter Address of voter No:"+i);
            sc.nextLine();
            String Address = sc.nextLine();
            if (Age>=18 && Name!=null) {
                person.setName(Name);
                person.setAdharId(AdharCard);
                person.setAge(Age);

                votingCard.setVoterId(RandomNumberGenerator());

                address.setCityName(Address);

// ---- RELATIONSHIP SETUP ----

// OneToOne
                person.setVoterId(votingCard);
                votingCard.setPerson(person);

// ManyToOne
                person.setAddress(address);

                list.add(person);        // ⭐ IMPORTANT
                address.setPersonList(list);
            }
            else{
                System.out.println("Wrong input Try again :(");
            }
        }

        return list;
    }

    private void AddVoterToSystem(){
       Address address=new Address();

       List<Person> plist=AddNewVoter();
       address.setPersonList(plist);

        AddressDAO addressDAO= new AddressDAOImpl();
        addressDAO.AddAddress(address);
    }

    private void DeleteVoter(){
        System.out.println("Enter Voter Adharcard No");
        Person person = new Person();
        person.setAdharId(sc.next());
       int IsPersonDelted= personDAO.DeletePerson(person);
       if (IsPersonDelted ==1){
           System.out.println("Voter is Deleted Successfully");
       }
       else {
           System.out.println("Voter is not deleted");
       }
    }

    private void UpdateVoter(){
        Address address = new Address();
        List<Person> personList=AddNewVoter();

        address.setPersonList(personList);
        AddressDAO.UpdateAddress(address);
        System.out.println("Information Updated successfully");
    }
//    publfic static void main(String[] args) {
//        VotingServicePerson n=new VotingServicePerson();
//        n.RandomNumberGenerator();
//    }
public void ExploreMenu(){
    System.out.println("Enter 1: for adding a new Voters");
    System.out.println("Enter 2: for Deleting a Voter");
    System.out.println("Enter 3: for Updating a Voter");
    System.out.println("Enter 4: for Show all Voters");
    System.out.println("Enter 5: for Exiting the Session");
    int key=sc.nextInt();
    switch (key)
    {
        case 1:
            AddVoterToSystem();
            break;
        case 2:
            DeleteVoter();
            break;
        case 3:
            UpdateVoter();
            break;
        case 4:
            AddressDAO.ShowAllVoters();
            break;
        case 5:
            System.out.println("Exited Successfully");
            break;
        default:
            System.out.println("Error, Wrong Input");
            break;
    }
}

}
