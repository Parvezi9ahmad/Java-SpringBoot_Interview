package com.examples.beanscope;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@Scope("prototype")
public class beanScopeController {

//	@Autowired
//	private Student student1;

//	@Autowired
//	private Student student2;
//
//	@Autowired
//	private Student student3;
//	
	public beanScopeController() {
		System.out.println("Student Controller Bean :" + this.hashCode());
	}

	@GetMapping("/student1")
	public Integer getSTudentAddress1() {
		return getData().hashCode();
	}

	@Lookup
	public Student getData() {
		return null;
	}

//	@GetMapping("/student2")
//	public Integer getSTudentAddress2() {
//		return student2.hashCode();
//	}
//	
//	@GetMapping("/student3")
//	public Integer getSTudentAddress3() {
//		return student3.hashCode();
//	}
}
