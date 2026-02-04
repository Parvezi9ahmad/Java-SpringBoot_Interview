package com.examples.beanscope;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Scope("prototype")
public class Student {
	public Student() {
		System.out.println("Student been created :" + this.hashCode());
	}

}
