package com.emp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.emp.employee.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}
