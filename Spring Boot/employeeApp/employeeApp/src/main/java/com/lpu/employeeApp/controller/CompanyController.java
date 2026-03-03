package com.lpu.employeeApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.employeeApp.entity.Company;
import com.lpu.employeeApp.entity.Employee;
import com.lpu.employeeApp.service.CompanyService;

@RestController
public class CompanyController {
	
	@Autowired
	private CompanyService cs;
	
	@PostMapping("/company")
	public Company saveCompany(@RequestBody Company c) {
		return cs.saveCompany(c);
	}
	
	@PostMapping("/company/{cId}")
	public Company saveEmployeestocompany(@PathVariable int cId, @RequestBody List<Employee> newEmp) {
		return cs.saveEmployeestocompany(cId, newEmp);
	}
}