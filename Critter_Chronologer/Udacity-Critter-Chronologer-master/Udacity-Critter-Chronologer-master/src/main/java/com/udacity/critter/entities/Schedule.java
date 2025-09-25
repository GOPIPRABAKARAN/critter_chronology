package com.udacity.critter.entities;

import lombok.Data;
import com.udacity.critter.user.EmployeeSkill;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;
import java.time.LocalDate;
import java.util.Set;
import jakarta.persistence.*;

@Entity
@Data
@Table
@NoArgsConstructor
public class Schedule implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToMany(targetEntity = Employee.class)
    private List<Employee> employees;

    @ManyToMany(targetEntity = Pet.class)
    private List<Pet> pets;
    private LocalDate date;

    @ElementCollection
    private Set<EmployeeSkill> activities;
}
