package com.examples.ObjectMappers;

import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

	@Autowired
	private UserService service;

	

	@GetMapping("/byid/{id}")
	public UserResponse getUserById(@PathVariable long id) {
		return service.getUserByID(id);
	}
	
	@PostMapping("/add")
	public UserResponse addUser(@RequestBody UserResponse response) {
		return service.postUser(response);
	}
}
