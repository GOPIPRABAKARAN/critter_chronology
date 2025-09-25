package com.udacity.critter.entities;

import lombok.NoArgsConstructor;
import lombok.Data;

import jakarta.persistence.*;
import java.util.List;
import java.io.Serializable;

@Entity
@Data
@Table
@NoArgsConstructor
public class Customer implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private String phoneNumber;
    private String notes;

    @OneToMany(targetEntity = Pet.class)
    private List<Pet> pets;
    public void insertPet(Pet pet) {
        pets.add(pet);
    }
}
