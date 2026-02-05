package com.secure;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class Controller {

	@GetMapping("/hello")
	public String hello() {
		return "Hello API";
	}

	@GetMapping("/hi")
	public String hi() {
		return "Hi API";
	}

	@GetMapping("/hey")
	public String hey() {
		return "Hey API";
	}
	
	//if we expose our api then it could be got hacked
	@GetMapping("/csrf")
	public CsrfToken getToken(HttpServletRequest request) {
		return (CsrfToken) request.getAttribute(CsrfToken.class.getName());
		
	}
}
