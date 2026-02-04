package com.examples.pathrequest;

import java.util.List;



public interface EmployeeDataRepository{
//extends JpaRepository<EmployeeData, Long> {

	List<EmployeeData> findByDept(String dept);

	EmployeeData findByNameAndDept(String name, String dept);
}
