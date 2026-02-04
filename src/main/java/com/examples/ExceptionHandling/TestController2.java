package com.examples.ExceptionHandling;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController2 {

	@GetMapping("/api4")
	public String getapi4() {
		int a = 10 / 0;
		return "api5";
	}

	@GetMapping("/api5")
	public String getapi5() {
		String s = null;
		s.length();
		return "api5";
	}
}
