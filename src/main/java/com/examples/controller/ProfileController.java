package com.examples.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProfileController {

//	@Autowired
//	private TwofactorAuthentication auth;

	@Autowired
	private Environment env;

	@GetMapping("/Hello")
	public String getMessage() {
		return "Hello Controller";
	}

	@GetMapping("/send2fa")
	public String is2fa() {
		
		Boolean is2fa = env.getProperty("feature.2fa.enabled", Boolean.class);
		
		String provider = env.getProperty("feature.2fa.provider", String.class);
		if (is2fa) {
			if (provider.equalsIgnoreCase("email")) {
				return provider;
			} else {
				return "Not informed";
			}
		} else {
			return provider;
		}
	}

}
