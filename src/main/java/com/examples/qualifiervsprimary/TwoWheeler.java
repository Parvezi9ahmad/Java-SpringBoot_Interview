package com.examples.qualifiervsprimary;

import org.springframework.stereotype.Component;

@Component("two")

public class TwoWheeler implements Vehicle {

	@Override
	public int noOfWheels() {

		return 2;
	}

}
