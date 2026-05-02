package com.VotingDAO;

import com.Entity.VotingCard;

public interface VotingCardDAO {
    public void AddVotingCard(VotingCard votingCard);
    public void DeleteVotingCard(VotingCard votingCard);
    public void UpdateVotingCard(VotingCard votingCard);
}
