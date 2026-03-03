package hibernate1;

import java.io.Serializable;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;



@Entity
public class Student1 implements Serializable{
	@Id
	private int StudentId;
	private String name;
	private long phone;
	
	public Student1() {
		
	}
	
	public int getStudentId() {
		return StudentId;
	}
	public void setStudentId(int id) {
		
		this.StudentId = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getPhone() {
		return phone;
	}
	public void setPhone(long phone) {
		this.phone = phone;
	}
	
	
	
	
	
}