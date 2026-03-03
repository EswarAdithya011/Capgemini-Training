package com.lpu;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Aadhar {
	@Id
	private int id;
	private String location;
	@OneToOne (mappedBy = "aadhar") // Used to achieve bi-directional mapping after removing person_Id column
	private Person person;
	// getter setter
	// no-args consrt
//	public Aadhar(int id, String location, Person person) {
//		super();
//		this.id = id;
//		this.location = location;
//		this.person = person;
//	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public Person getPerson() {
		return person;
	}
	public void setPerson(Person person) {
		this.person = person;
	}
	
}
