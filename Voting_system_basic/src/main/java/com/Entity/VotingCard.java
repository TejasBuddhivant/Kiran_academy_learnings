package com.Entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VotingCard {
    @Id
    private String voterId;

    @OneToOne(mappedBy = "VoterId",cascade = CascadeType.ALL)
    private Person person;

}
