package ManyToMany;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import java.util.*;

@Entity
public class Student2 {
	@Id
	private int id;
	private String name;
	private String phone;
	@ManyToMany
	private List<Subject> subjects;
	
	public List<Subject> getSubjects() {
		return subjects;
	}
	public void setSubjects(List<Subject> subjects) {
		this.subjects = subjects;
	}
	public int getId() {
		return id;
	}
	public Student2(int id, String name, String phone, List<Subject> subjects) {
		super();
		this.id = id;
		this.name = name;
		this.phone = phone;
		this.subjects = subjects;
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
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	
	
	
}
