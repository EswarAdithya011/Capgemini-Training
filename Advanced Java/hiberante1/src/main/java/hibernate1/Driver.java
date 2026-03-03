package hibernate1;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import jakarta.persistence.EntityTransaction;

public class Driver {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Query query = em.createQuery("select s from student s");
		List<Student1> students = query.getResultList();
		// Student student = (Student)query.getSingleResult(); // If u r getting single result
		for (Student1 s : students) {
			System.out.println(s.getStudentId());
			System.out.println(s.getName());
			System.out.println(s.getPhone());
			System.out.println("------------------------");
		}
	}
}
