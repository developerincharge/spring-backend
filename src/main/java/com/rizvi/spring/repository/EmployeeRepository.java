package com.rizvi.spring.repository;

import com.rizvi.spring.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    //Employee createEmployee(Employee employee);
}
