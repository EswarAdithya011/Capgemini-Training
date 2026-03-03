package com.lpu.entity;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;

@Entity
public class Collage {
	private int id;
	private String name;
	
	public Collage(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	
}	
