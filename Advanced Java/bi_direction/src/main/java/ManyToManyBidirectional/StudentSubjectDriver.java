package ManyToManyBidirectional;

import java.util.Arrays;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class StudentSubjectDriver {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Query q = em.createNamedQuery("update ");
		Student student1 = new Student();
		student1.setId(68);
		student1.setName("ram");
		
		Student student2 = new Student();
		student2.setId(69);
		student2.setName("balaram");
		
		Subject subject1 = new Subject();
		subject1.setId(161);
		subject1.setName("java");
		
		Subject subject2 = new Subject();
		subject2.setId(241);
		subject2.setName("postgre-sql");
		
		student1.setSubjects(Arrays.asList(subject1, subject2)); // give subjects to students
		student2.setSubjects(Arrays.asList(subject1, subject2)); // give subjects to students
		
		subject1.setStudents(Arrays.asList(student1, student2)); // give students to subjects
		subject2.setStudents(Arrays.asList(student1, student2)); // give students to subjects
		
		
		et.begin();
		em.persist(student1);
		em.persist(student2);
		em.persist(subject1);
		em.persist(subject2);
		et.commit();

	}

}
