package OneToMany;

import jakarta.persistence.*;
import java.util.*;

public class AccountBankDriver {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager(); // CRUD Operations
		EntityTransaction et = em.getTransaction();  // DML -> To handling Transactions.
		
		Account a1 = new Account();
		a1.setId(10);
		a1.setName("raja");
		a1.setBalance(50.00);
		
		Account a2 = new Account();
		a2.setId(11);
		a2.setName("rani");
		a2.setBalance(-50.00);
		
		Bank b = new Bank();
		b.setId(101);
		b.setName("SBI");
		b.setLocation("manali");
		
		List<Account> list = new ArrayList<Account>();
		list.add(a1);
		list.add(a2);
		
		b.setAccounts(list);
		
		et.begin();
		em.persist(a1);
		em.persist(a2);
		em.persist(b);
		et.commit();
		
	}
}
