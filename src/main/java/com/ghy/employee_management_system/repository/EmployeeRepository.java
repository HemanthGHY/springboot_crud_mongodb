package com.ghy.employee_management_system.repository;

import com.ghy.employee_management_system.model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends MongoRepository<Employee,String> {

    Optional<Employee> findByEmail(String email);

    boolean existsByEmail(String email);

    List<Employee> findByDepartment(String department);

    List<Employee> findByNameContainingIgnoreCase(String name);

    List<Employee> findBySalaryGreaterThan(Double salary);

    List<Employee> findBySalaryBetween(Double min, Double max);

}