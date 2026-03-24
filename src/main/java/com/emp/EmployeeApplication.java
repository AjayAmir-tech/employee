package com.emp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableCaching
@EnableScheduling

//@OpenAPIDefinition(
//    info = @Info(
//        title = "Employee Management API",
//        version = "1.0",
//        description = "This API manages employee operations like create, update, delete, fetch."
//    )
//)
public class EmployeeApplication {
	


	public static void main(String[] args) {
		SpringApplication.run(EmployeeApplication.class, args);
	}

}
