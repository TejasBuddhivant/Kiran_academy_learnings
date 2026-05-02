package com.VotingDAO;

import com.Entity.Address;

public interface AddressDAO {
    public void AddAddress(Address address);
    public int DeleteAddress(Address address);
    public int UpdateAddress(Address address);
    public void ShowAllVoters();
}
