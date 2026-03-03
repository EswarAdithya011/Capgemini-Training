package com.lpu;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class AadharPersonDriver {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Person person = new Person();
		person.setId(10);
		person.setName("ram");
		
		Aadhar aadhar = new Aadhar();
		aadhar.setId(101);
		aadhar.setLocation("Bharat");
		
		person.setAadhar(aadhar); // give aadhar to person
		aadhar.setPerson(person); // give person to aadhar
		
		et.begin();
		em.persist(aadhar);
		em.persist(person);
		et.commit();
	}
}
