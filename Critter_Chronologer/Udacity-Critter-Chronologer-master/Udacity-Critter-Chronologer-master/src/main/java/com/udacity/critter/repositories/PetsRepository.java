package com.udacity.critter.repositories;
import com.udacity.critter.entities.Pet;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PetsRepository extends JpaRepository<Pet, Long> {
    List<Pet> getAllByCustomerId(Long customerId);
}
