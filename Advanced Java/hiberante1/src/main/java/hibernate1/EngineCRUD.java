package hibernate1;

import jakarta.persistence.*;

public class EngineCRUD {

    EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("dev");
    EntityManager em = emf.createEntityManager();
    EntityTransaction et = em.getTransaction();

    // -------- INSERT --------
    public void saveEngine(Engine e) {

        et.begin();
        em.persist(e);
        et.commit();
    }

    // -------- UPDATE --------
    public void updateEngineCC(int id, int newCC) {

        et.begin();

        Engine e = em.find(Engine.class, id);
        if (e != null) {
            e.setCc(newCC);
        }

        et.commit();
    }

    // -------- FIND --------
    public void findEngine(int id) {

        Engine e = em.find(Engine.class, id);

        if (e != null) {
            System.out.println("Id : " + e.getId());
            System.out.println("CC : " + e.getCc());
        }
    }

    // -------- DELETE --------
    public void deleteEngine(int id) {

        et.begin();

        Engine e = em.find(Engine.class, id);
        if (e != null) {
            em.remove(e);
        }

        et.commit();
    }
}
