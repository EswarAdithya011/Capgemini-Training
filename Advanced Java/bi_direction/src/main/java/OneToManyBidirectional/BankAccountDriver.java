package OneToManyBidirectional;

import java.util.Arrays;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class BankAccountDriver {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Bank bank = new Bank();
		bank.setId(131);
		bank.setName("SBI");
		
		Account account1 = new Account();
		account1.setId(14);
		account1.setName("Ram");
		
		Account account2 = new Account();
		account2.setId(12);
		account2.setName("Krishna");
		
		bank.setAccounts(Arrays.asList(account1, account2)); // give accounts to bank
		
		account1.setBank(bank); // give bank(SBI) to account
		account2.setBank(bank); // give bank(SBI) to account
		
		et.begin();
		em.persist(bank);
		em.persist(account1);
		em.persist(account2);
		et.commit();
	}
}
