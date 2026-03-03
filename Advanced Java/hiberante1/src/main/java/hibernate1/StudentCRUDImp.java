package hibernate1;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class StudentCRUDImp implements StudentCRUD {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	EntityManager em = emf.createEntityManager(); // CRUD Operations
	EntityTransaction et = em.getTransaction();

	@Override
	public void saveStudent(Student1 s) {
		et.begin();
		em.persist(s);
		et.commit();
	}

	@Override
	public void updateStudentName(int id, String name) {
		Student1 s = em.find(Student1.class, id);
		s.setName(name);
		et.begin();
		em.merge(s);
		et.commit();
	}

	@Override
	public void updateStudentPhone(int id, long phone) {
		Student1 s = em.find(Student1.class, id);
		s.setPhone(phone);
		et.begin();
		em.merge(s);
		et.commit();
	}

	@Override
	public void deleteStudent(int id) {
		Student1 student = em.find(Student1.class, id);

		et.begin();
		em.remove(student);
		et.commit();
	}
	
	@Override
	public void findStudent(int id) {
		Student1 student = em.find(Student1.class, id);
		System.out.println("id = " + student.getStudentId());
		System.out.println("Name = " + student.getName());
		System.out.println("Phone = "+ student.getPhone());
	}

}