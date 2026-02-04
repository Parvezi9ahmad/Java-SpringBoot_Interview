package com.examples.controller;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile({"dev","test"})
public class Dept {

	public Dept() {
		System.out.println("Department object has been created.....");
	}

}
