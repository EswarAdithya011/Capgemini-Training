package com.lpu.employeeApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lpu.employeeApp.entity.Company;
import com.lpu.employeeApp.entity.Employee;
import com.lpu.employeeApp.repository.CompanyRepo;

@Service
public class CompanyService {

	@Autowired
	CompanyRepo cr;

	public Company saveCompany(Company c) {
		c.getEmp().forEach((emp) -> emp.setCompany(c));

		return cr.save(c);
	}

	public void deleteCompany(Company c) {
		cr.delete(c);
	}

	public List<Company> findallCompany() {
		return cr.findAll();
	}

	public Company findCompanyById(int id) {
		return cr.findById(id).orElse(null);
	}

	public Company saveEmployeestocompany(int cId, List<Employee> newEmp) {
		Company c = findCompanyById(cId);
		c.getEmp().addAll(newEmp);
		return saveCompany(c);
	}

}