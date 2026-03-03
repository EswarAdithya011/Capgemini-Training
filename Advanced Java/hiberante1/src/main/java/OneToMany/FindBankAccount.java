package OneToMany;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import java.util.*;

public class FindBankAccount {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager(); // CRUD Operations
		EntityTransaction et = em.getTransaction();  // DML -> To handling Transactions.
		
		Bank bank = em.find(Bank.class, 101);
		System.out.println("--------------------Bank-----------------------");
		System.out.println(bank.getId());
		System.out.println(bank.getName());
		System.out.println(bank.getLocation());
		
		List<Account> list = bank.getAccounts();
		for (Account a : list) {
			System.out.println("--------------------Account-----------------------");
			System.out.println(a.getId());
			System.out.println(a.getName());
			System.out.println(a.getBalance());
		}
		
	}

}
