package com.examples.pathrequest;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeDataController {
//
//	@Autowired
//	private EmployeeDataRepository repo;
//	
//	@GetMapping("/emp/{id}")
//	public EmployeeData getEmployee(@PathVariable long id) {
//		
//		return repo.findById(id).orElseThrow(()->new RuntimeException("No Id Found"));
//		
//	}
//
//	@GetMapping("/emps")
//	public List<EmployeeData> getEmployees(@RequestParam(required=false) String dept){
//
//		if (dept==null || dept.isEmpty()) {
//			return repo.findAll();
//		}else {
//			return repo.findByDept(dept);
//		}
//	}
//	
//	@GetMapping("/byname/{name}/{dept}")
//	public EmployeeData getEmployeeNameAndDept(@PathVariable String name,@PathVariable String dept) {
//		return repo.findByNameAndDept(name, dept);
//	}
}
