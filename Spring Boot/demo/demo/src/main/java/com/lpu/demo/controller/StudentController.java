package com.lpu.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.demo.entity.Student;
import com.lpu.demo.service.StudentService;

@RestController
public class StudentController {
	@Autowired
	private StudentService service;
	
	@PostMapping("/student")
	public Student save(@RequestBody Student student) {
		return service.saveStudent(student);
		
	}
	
	@GetMapping("/student/{id}")
	public Student fetchStudentById(@PathVariable int id) {
		return service.findStudentById(id);
	}
	
	@DeleteMapping("/student")
	public String deleteStudentById(@RequestBody Student student) {
		service.deleteStudent(student);
		return "student deleted";
	}
	
	@GetMapping("/student")
	public List<Student> findStudents(){
		return service.findAllStudents();
		
	}
	
}