package com.lpu;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Employee {
	private int id;
	private String name;
	private double sal;
	
	public Employee() {};
	
	
	public Employee(@Value("107") int id, @Value("xyz") String name, @Value("400000.0") double sal) {
		super();
		this.id = id;
		this.name = name;
		this.sal = sal;
	}
	public int getId() {
		return id;
	}
//	@Value("108")
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
//	@Value("Gootam Gadu")
	public void setName(String name) {
		this.name = name;
	}
	public double getSal() {
		return sal;
	}
//	@Value("425000.0")
	public void setSal(double sal) {
		this.sal = sal;
	}
	
	
}
