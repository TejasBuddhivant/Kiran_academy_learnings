package com.VotingDAO;

import com.Entity.Person;

public interface PersonDAO {
    public void AddPerson(Person person);
    public int DeletePerson(Person person);
}
