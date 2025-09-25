package com.udacity.jdnd.course3.critter.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@NoArgsConstructor
public class CustomerModel {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long id;
    private String name;
    private String phoneNumber;
    private String notes;

    @OneToMany(mappedBy="customerModel")
    private List<PetModel> pets = new ArrayList<>();
}

