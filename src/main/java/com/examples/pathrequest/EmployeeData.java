package com.examples.pathrequest;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

//@Table
//@Entity
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Setter
@Getter
public class EmployeeData {
	
//	@Id
//	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	
	//@Column(name="name")
	private String name;
	
	//@Column(name="dept")
	private String dept;

}
