package com.lpu.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lpu.demo.entity.Student;
import com.lpu.demo.repository.StudentRepository;

@Service  //(It is mandatory or else we need to use @Component)
public class StudentService {
	@Autowired
	private StudentRepository repository;
	
//	public StudentService(StudentRepository repository) {
//		super();
//		this.repository = repository;
//	}
	

//	public StudentService() {
//		super();
//	}

	
	public Student findStudentById(int id) {
//		Optional<Student> optional=repository.findById(id);
//		if(optional.isPresent()) {
//			return optional.get();
//		}
//		return null;
		return repository.findById(id).orElse(null);
		
		
	}
	
	public Student saveStudent(Student student) {
		return repository.save(student);
		
	}
	public void deleteStudent(Student student) {
		repository.delete(student);
	}
	
	 public List<Student> findAllStudents() {
	        return repository.findAll();
	    }
	
	
}