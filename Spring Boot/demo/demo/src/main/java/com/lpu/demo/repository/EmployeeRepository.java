package com.lpu.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lpu.demo.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    List<Employee> findByName(String name);

    List<Employee> findByDepartment(String department);

    Employee findByPhone(long phone);

    Employee findByEmail(String email);
}