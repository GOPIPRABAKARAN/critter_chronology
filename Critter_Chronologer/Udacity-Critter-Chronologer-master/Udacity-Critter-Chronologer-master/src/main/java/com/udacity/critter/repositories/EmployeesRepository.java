package com.udacity.critter.repositories;
import com.udacity.critter.entities.Employee;
import java.time.DayOfWeek;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface EmployeesRepository extends JpaRepository<Employee, Long> {
    List<Employee> getAllByDaysAvailableContains(DayOfWeek dayOfWeek);
}
