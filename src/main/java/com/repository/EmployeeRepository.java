package com.repository;

import com.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

//    Derived Method for search operation

    public List<Employee>findByFirstname(String firstname);
    public List<Employee>findByLastname(String lastname);
    public List<Employee>findByDepartment(String dept);
    public List<Employee>findByDesignation(String desig);
}
