package hibernate2;

import java.util.Arrays;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Driver {

	public static void main(String[] args) {

		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		// ---- Student 1 ----
		Student s = new Student();
		s.setStudentId(new StudentId(888, "xyz"));
		s.setAge(20);
		s.setName("Vamsi");
		s.setSubjects(Arrays.asList("java", "sql"));

		Address address1 = new Address();
		address1.setCity("hyderabad");
		address1.setPincode("5289");
		address1.setHouseNumber(123);

		s.setAddress(address1);   // set embedded address

		// ---- Student 2 ----
		Student s2 = new Student();
		s2.setStudentId(new StudentId(999, "abc"));
		s2.setAge(21);
		s2.setName("Ajay");
		s2.setSubjects(Arrays.asList("cpp", "sql"));

		Address address2 = new Address();
		address2.setCity("delhi");
		address2.setPincode("110001");
		address2.setHouseNumber(456);

		s2.setAddress(address2);

		// ---- Persist ----
		et.begin();

		em.persist(s);
		em.persist(s2);

		et.commit();

		System.out.println("Saved successfully");

		em.close();
		emf.close();
	}
}