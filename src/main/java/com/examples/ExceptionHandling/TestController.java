package com.examples.ExceptionHandling;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

	@GetMapping("/api1")
	public String method1() {

		int a = 10 / 0;
		return "Hello";
	}

	@GetMapping("/api2")
	public String method2() {
		String s = null;
		s.length();
		return "Hey";
	}

	@GetMapping("/api3")
	public String method3() throws TestException {

		throw new TestException("This is Test Exception");
	}
}
