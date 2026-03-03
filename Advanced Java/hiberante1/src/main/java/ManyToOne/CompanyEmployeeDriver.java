package ManyToOne;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import java.util.*;

public class CompanyEmployeeDriver {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager(); // CRUD Operations
		EntityTransaction et = em.getTransaction();  // DML -> To handling Transactions.
		
		Company company = new Company(101, "Cap", "Bangalore");
		
		Employee1 employee1 = new Employee1(10, "anjan",30.00, company);
		Employee1 employee2 = new Employee1(11, "vamsi", 10.00, company);
		
		et.begin();
		em.persist(employee1);
		em.persist(employee2);
		em.persist(company);
		et.commit();
		
	}

}
