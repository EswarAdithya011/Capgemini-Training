package com.lpu.dao;

import org.springframework.stereotype.Repository;
import jakarta.persistence.*;

import com.lpu.entity.Car;

@Repository
public class CarDao {

	private EntityManagerFactory emf =
			Persistence.createEntityManagerFactory("dev");

	public void save(Car car) {

		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		et.begin();
		em.persist(car);
		et.commit();
		em.close();
	}
}