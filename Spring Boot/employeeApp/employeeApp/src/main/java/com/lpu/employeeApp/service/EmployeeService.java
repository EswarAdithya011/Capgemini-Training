package com.lpu.employeeApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lpu.employeeApp.entity.Employee;
import com.lpu.employeeApp.repository.EmployeeRepo;

@Service
public class EmployeeService {
	
	@Autowired
	EmployeeRepo er;
	
	public Employee saveEmployee(Employee e) {
		return er.save(e);
	}
	
	public Employee findEmployeeById(int id) {
		return er.findById(id).orElse(null);
	}
	
	public List<Employee> findallEmployee(){
		return er.findAll();
	}
	
	public void deleteEmployee(Employee e) {
		er.delete(e);
	}
}