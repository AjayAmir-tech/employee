package com.emp.controller;

import java.io.IOException;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import com.emp.employee.Employee;
import com.emp.repository.EmployeeRepository;

@RestController
@CrossOrigin("*")
//@CrossOrigin("http://localhost:4200")
@RequestMapping(value="/oneEmp")
public class EmployeeController {
	
	@Autowired
	EmployeeRepository er;
	
	
	
	/**             --->Alt + Shift +J
	 * @param name
	 * @return
	 */
	@GetMapping(value= "/getByName/{name}")
	public Employee getMethodName(@PathVariable String name) {
		return er.findByName(name).orElseThrow(()-> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Employee not found with name: " + name));
	}
	
	
//	@Scheduled(cron  = "0 */5 * * * *")
////	@Scheduled(fixedDelay = 10000)
//	public void runTask() {
//	    System.out.println("Running at: " + LocalTime.now());
//
//	   
//	    try {
//	    	 if (Math.random() > 0.5) {
//	 	        throw new RuntimeException("Oops! Random failure");
//	 	    }
//	        System.out.println("Running safe task");
//	    } catch (Exception e) {
//	        System.err.println("Error occurred: " + e.getMessage());
//	    }
//	}
	
	
	@GetMapping(value="getEmp",name = "aj")
	public List<Employee> getEMp(){
		return er.findAll();
	}
	

	@Cacheable(value = "employees")
	@GetMapping(value="getEmp/{a}")
	public Employee getEmp(@PathVariable int a) {
		simulateSlowService(); 
		return er.findById(a).get();
	}
	

	@GetMapping("page")
	public List<Employee> getuser(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="3") int size)
	{
		PageRequest pr = PageRequest.of(page, size);
		Page<Employee> value = er.findAll(pr);
		return value.toList(); 
	}
	
	
	private void simulateSlowService() {
		try {
			Thread.sleep(5000);
		} 
		catch (InterruptedException e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	
	@PostMapping(value="/postEmp")
	public String postEmp(@RequestBody Employee e, @RequestParam MultipartFile file) throws IOException {
		
		e.setData(file.getBytes());
		er.save(e);
		return "Saved aling with "+file.getOriginalFilename()+ " file";
	}
	
	
	@DeleteMapping(value ="deleteEmp")
	public String deleteEmp() {
		er.deleteAll();
		return "All datas are deleted";
	}
	
	
	@CacheEvict(value="employees", key = "#a")
	@DeleteMapping(value ="deleteEmp/{a}")
	public String deleteEmp(@PathVariable int a) {
		er.deleteById(a);
		return "id number data deleted sucesfully";
	}
	
	@CachePut(value="employees", key = "#a")
	@PutMapping(value="putEmp/{a}")
	public String updateEmp(@PathVariable int a ,@RequestBody Employee b) {
		Employee emp = er.findById(a).get();
//		emp=b;
		emp.setAge(b.getAge());
		emp.setGender(b.getGender());
		emp.setName(b.getName());
		emp.setSalary(b.getSalary());
	
		er.save(emp);
		return "updated successfully";
		
	}
	
	@DeleteMapping(value = "/softDelete")
	public int softDelete(@RequestParam int id) {
		return er.softDelete(id);
		
	}
	
	
	
	
	

}
