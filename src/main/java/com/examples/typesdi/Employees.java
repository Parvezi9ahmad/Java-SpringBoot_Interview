package com.examples.typesdi;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Setter
@Component
@Getter

public class Employees {

	private long Id;
	private String name;
}
