package com.examples.qualifiervsprimary;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VehicleController {

	@Autowired
	@Qualifier("two")
	private Vehicle vehicle;
	
	@Autowired
	@Qualifier("second")
	private Employee employee;
	
	@GetMapping("/vehicle")
	public int noofvehicle() {
	     System.out.println(employee.getId());
		return vehicle.noOfWheels();
	}
}
