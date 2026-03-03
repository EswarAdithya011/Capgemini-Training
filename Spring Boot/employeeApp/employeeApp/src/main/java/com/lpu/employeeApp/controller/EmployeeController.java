package com.lpu.employeeApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.employeeApp.entity.Employee;
import com.lpu.employeeApp.service.EmployeeService;

@RestController
public class EmployeeController {
	@Autowired
	EmployeeService es;
	
	@PostMapping("/employee")
	public Employee saveEmployee(@RequestBody Employee e) {
		return es.saveEmployee(e);
	}
	
	
}