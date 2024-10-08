package com.emp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.emp.employee.Employee;
import com.emp.repository.EmployeeRepository;

@RestController
@CrossOrigin("*")
//@CrossOrigin("http://localhost:4200")
@RequestMapping(value="/oneEmployee")
public class EmployeeController {
	
	@Autowired
	EmployeeRepository er;
	
	@PostMapping(value="/postEmp")
	public String postEmp(@RequestBody Employee e) {
		er.save(e);
		return "Saved";
	}
	
	@GetMapping(value="getEmp")
	public List<Employee> getEMp(){
		return er.findAll();
	}
	
	@GetMapping(value="getEmp/{a}")
	public Employee getEmp(@PathVariable int a) {
		return er.findById(a).get();
	}
	
	@DeleteMapping(value ="deleteEmp")
	public String deleteEmp() {
		er.deleteAll();
		return "All datas are deleted";
	}
	
	@DeleteMapping(value ="deleteEmp/{a}")
	public String deleteEmp(@PathVariable int a) {
		er.deleteById(a);
		return "id number data deleted sucesfully";
	}
	
	@PutMapping(value="putEmp/{a}")
	public String updateEmp(@PathVariable int a ,@RequestBody Employee b) {
		Employee emp = er.findById(a).get();
		emp=b;
//		emp.setAge(b.getAge());
//		emp.setGender(b.getGender());
//		emp.setName(b.getName());
//		emp.setSalary(b.getSalary());
	
		er.save(emp);
		return "updated successfully";
		
	}
	
	
	

}
