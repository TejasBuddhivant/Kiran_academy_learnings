package com.Entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Person {
    @Id
    private String AdharId;
    private String Name;
    private int Age;


    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "VoterId",nullable = true)
    private VotingCard VoterId;

@ManyToOne(cascade = CascadeType.ALL)
@JoinColumn(name = "AddressID",nullable = true)
    private Address Address;
}
