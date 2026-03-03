package hibernate1;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class FindStudentId {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager(); // CRUD Operations
		
		Student1 student = em.find(Student1.class, 3);
		System.out.println("id = " + student.getStudentId());
		System.out.println("Name = " + student.getName());
		System.out.println("Phone = "+ student.getPhone());
	} 

}