package HibernateLifeCycle;

import ManyToManyBidirectional.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class HLC {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Student s = new Student(); // Transient State
		s.setId(56);
		s.setName("Nene");
		
		et.begin();
		em.merge(s); // Persistent State
		s.setName("AAA");
		em.detach(s); // Detach State // We don't use detach in our projects
		s.setName("BB");
//		em.merge(s); // Persistent
//		em.remove(s); // Remove State
		et.commit();

	}

}
