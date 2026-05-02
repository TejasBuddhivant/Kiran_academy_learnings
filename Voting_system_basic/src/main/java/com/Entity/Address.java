package com.Entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int pincode;
    private String CityName;
    @OneToMany(mappedBy = "Address",cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    List<Person> personList;
}
