package com.udacity.critter.repositories;
import com.udacity.critter.entities.Pet;
import com.udacity.critter.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import com.udacity.critter.entities.Schedule;
import java.util.List;
public interface SchedulesRepository extends JpaRepository<Schedule, Long> {
    List<Schedule> getAllByPetsIn(List<Pet> pets);
    List<Schedule> getAllByEmployeesContains(Employee employee);
    List<Schedule> getAllByPetsContains(Pet pet);
}
