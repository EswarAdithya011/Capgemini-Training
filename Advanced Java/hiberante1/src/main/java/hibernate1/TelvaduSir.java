package hibernate1;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class TelvaduSir {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		System.out.print(emf);
	}
}
