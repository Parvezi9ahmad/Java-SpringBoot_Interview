package com.examples.mainclasses;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.examples.entities.Employee;

public class Comparablecomparator {

	public static void main(String[] args) {
		Employee e1 = new Employee(1, "Sachit", 25);
		Employee e2 = new Employee(3, "Kunal", 21);
		Employee e3 = new Employee(4, "Sumit", 28);
		Employee e4 = new Employee(2, "Pushp", 31);
		Employee e5 = new Employee(5, "Manas", 18);

//		System.out.println(e2.compareTo(e1));
//		System.out.println(e2.compareTo(e3));
		List<Employee> listEmployess = new ArrayList<>();
		listEmployess.add(e1);
		listEmployess.add(e2);
		listEmployess.add(e3);
		listEmployess.add(e4);
		listEmployess.add(e5);
		Collections.sort(listEmployess, (a, b) -> {
			if (a.getAge() == b.getAge()) {
				return 0;
			} else if (a.getAge() > b.getAge()) {
				return -1;
			} else {
				return 1;
			}
		});

		getEmployess(listEmployess);
		System.out.println("listEmployess " + listEmployess);


	}
	public static void getEmployess(List<Employee> employess) {
		for (Employee e : employess) {
			System.out.println("Id:" + e.getId() + " Name:" + e.getName() + " Age:" + e.getAge());
		}
	}

}
