package com.lpu.entity;

import org.springframework.stereotype.Component;
import jakarta.persistence.*;

@Entity
@Component          // <-- ADD THIS
public class Engine {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String type;
	private int horsepower;

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public int getHorsepower() {
		return horsepower;
	}

	public void setHorsepower(int horsepower) {
		this.horsepower = horsepower;
	}
}