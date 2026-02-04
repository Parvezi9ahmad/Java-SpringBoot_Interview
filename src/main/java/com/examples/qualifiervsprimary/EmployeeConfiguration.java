package com.examples.qualifiervsprimary;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class EmployeeConfiguration {

	@Bean("first")
	@Primary
	public Employee getEmployee1() {
		return new Employee(1L,"Parvez");
	}
	
	@Bean("second")
	public Employee getEmployee2() {
		return new Employee(2L,"Ahmad");
	}
}
