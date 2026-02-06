package com.examples.filterandinterceptor.filters;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/app")
public class AdminController {

	@GetMapping("/admin")
	public void getAdmin(HttpServletRequest request) {
		System.out.println("Thread ID ->" + request.getAttribute("threadId") + " Request number  "
				+ request.getAttribute("requestNumber") + " Entered in Admin");
	}
}
