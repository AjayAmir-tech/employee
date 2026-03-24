package com.emp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.emp.employee.Employee;

import jakarta.transaction.Transactional;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	
	public Optional<Employee> findByName(String name);
	
	@Modifying
	@Transactional
	@Query(value="update employee_table set is_deleted=true where id =?",nativeQuery = true)
	public int softDelete(int id);

}
