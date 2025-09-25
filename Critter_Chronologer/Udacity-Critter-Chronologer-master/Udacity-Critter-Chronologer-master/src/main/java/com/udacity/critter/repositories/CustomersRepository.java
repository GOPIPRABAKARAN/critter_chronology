package com.udacity.critter.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import com.udacity.critter.entities.Customer;
public interface CustomersRepository extends JpaRepository<Customer, Long> {
}
