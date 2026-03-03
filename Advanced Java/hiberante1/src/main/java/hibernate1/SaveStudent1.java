package hibernate1;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class SaveStudent1 {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager(); // CRUD Operations
		EntityTransaction et = em.getTransaction();  // DML -> To handling Transactions.
		
		Student1 s = new Student1();
		s.setStudentId(4);
		s.setName("four");
		s.setPhone(123478);
		
		Student1 s1 = new Student1();
		s1.setStudentId(2);
		s1.setName("two");
		s1.setPhone(1234568);
		
		Student1 s3 = new Student1();
		s3.setStudentId(3);
		s3.setName("three");
		s3.setPhone(145678);
		
		et.begin();
		em.persist(s); // Calls the methods.
		em.persist(s1);
		em.persist(s3);
		et.commit();
	}

}