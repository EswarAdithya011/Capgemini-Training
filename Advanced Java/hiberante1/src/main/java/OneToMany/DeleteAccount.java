package OneToMany;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class DeleteAccount {
    public static void main(String[] args) {

        EntityManagerFactory emf =Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        // Find account with id = 101
        Account acc = em.find(Account.class, 11); // We can't delete 

        if (acc != null) {

            et.begin();
            em.remove(acc);   // DELETE operation
            et.commit();

            System.out.println("Account with ID 101 deleted successfully");
        } else 
            System.out.println("Account not found");

        em.close();
        emf.close();
    }
}
