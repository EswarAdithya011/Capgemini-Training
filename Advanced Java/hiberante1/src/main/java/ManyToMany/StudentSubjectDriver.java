package ManyToMany;

import java.util.Arrays;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import java.util.*;

public class StudentSubjectDriver {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager(); // CRUD Operations
		EntityTransaction et = em.getTransaction();
		
		Subject subject1 = new Subject(101, "java", "ravi");
		Subject subject2 = new Subject(102, "sql", "vaishnav");
		
		List<Subject> subjects = Arrays.asList(subject1, subject2);
		
		Student2 student1 = new Student2(10, "vamshi", "098", subjects);
		Student2 student2 = new Student2(11, "vamsi", "4567", subjects);
		
		et.begin();
		em.persist(subject1);
		em.persist(subject2);
		em.persist(student1);
		em.persist(student2);
		et.commit();		
 		
	}
}
