package com.examples.qualifiervsprimary;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("four")
@Primary
public class FourWheeler implements Vehicle {

	@Override
	public int noOfWheels() {

		return 4;
	}

}
