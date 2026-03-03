package TimeStamps;

import jakarta.persistence.*;
import java.time.LocalDate;

public class BookDriver {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("dev");

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        // ================= CREATE =================
        Book b = new Book();
        b.setName("Hibernate Mastery");
        b.setAuthor("Eswar");
        b.setPrice(599.99);
        b.setPublishDate(LocalDate.now());
        b.setType(BookType.TECH);
        b.setDescription("Complete Hibernate Guide");

        et.begin();
        em.persist(b);
        et.commit();

        System.out.println("Book Saved");

        // ================= FETCH =================
        Book fetched = em.find(Book.class, b.getId());
        System.out.println("Fetched Book: " + fetched.getName());

        // ================= UPDATE =================
        et.begin();
        fetched.setPrice(799.99);
        et.commit();

        System.out.println("Book Updated");

        em.close();
        emf.close();
    }
}
