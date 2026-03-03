package com.lpu.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.lpu.demo.entity.Employee;
import com.lpu.demo.service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    // 1️⃣ POST - Add employee
    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {
        return service.save(employee);
    }

    // 2️⃣ GET - Fetch all
    @GetMapping
    public List<Employee> getAllEmployees() {
        return service.getAll();
    }

    // 3️⃣ GET by ID (query param)
    @GetMapping(params = "id")
    public Employee getEmployeeById(@RequestParam int id) {
        return service.getById(id);
    }

    // 4️⃣ DELETE by ID (query param)
    @DeleteMapping
    public String deleteEmployee(@RequestParam int id) {
        service.deleteById(id);
        return "Employee deleted";
    }

    // 5-8️⃣ SEARCH APIs
    @GetMapping("/search")
    public Object searchEmployees(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String department,
            @RequestParam(required = false) Long phone,
            @RequestParam(required = false) String email) {

        if (name != null)
            return service.getByName(name);

        if (department != null)
            return service.getByDepartment(department);

        if (phone != null)
            return service.getByPhone(phone);

        if (email != null)
            return service.getByEmail(email);

        return "Provide valid search parameter";
    }
}