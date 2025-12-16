
package com.assignment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication//it is a configuration @componentscan and @enableautoconfiguration like tomcat,hibernate,
public class AssignmentCrudApplication {

	public static void main(String[] args) {
		SpringApplication.run(AssignmentCrudApplication.class, args);
	}

}
