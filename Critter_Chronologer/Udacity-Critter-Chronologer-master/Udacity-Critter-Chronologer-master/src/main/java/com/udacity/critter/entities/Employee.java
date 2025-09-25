package com.udacity.critter.entities;

import lombok.Data;
import com.udacity.critter.user.EmployeeSkill;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Set;
import java.time.DayOfWeek;
import jakarta.persistence.*;

@Entity
@Data
@Table
@NoArgsConstructor
public class Employee implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;

    @ElementCollection
    private Set<DayOfWeek> daysAvailable;

    @ElementCollection
    private Set<EmployeeSkill> skills;

}
