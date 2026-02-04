package com.examples.typesdi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DITesypesController {

	private final Employees employee;
	
	@Autowired
	private Employees emploee1;

	@Autowired()
	public DITesypesController(Employees employee) {
		this.employee = employee;
	}

	@GetMapping("/di")
	public Employees getEmploye() {
		emploee1.setId(1L);
		 
		return employee;
	}
}
