package com.udacity.critter.services;

import com.udacity.critter.entities.*;
import com.udacity.critter.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.List;

@Service
public class CustomersService {
    @Autowired
    private PetsRepository petsRepository;
    public List<Customer> getAllCustomers() {
        return customersRepository.findAll();
    }
    public Customer getCustomerByPetId(long petId) {
        return petsRepository.getOne(petId).getCustomer();
    }
    public Customer saveCustomer(Customer customer, List<Long> petIds) {
        List<Pet> pets = new ArrayList<>();
        if (petIds != null && !petIds.isEmpty()) {
            pets = petIds.stream().map((petId) -> petsRepository.getOne(petId)).collect(Collectors.toList());
        }
        customer.setPets(pets);
        return customersRepository.save(customer);
    }
    @Autowired
    private CustomersRepository customersRepository;
}
