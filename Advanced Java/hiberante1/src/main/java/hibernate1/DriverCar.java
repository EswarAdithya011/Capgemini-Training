package hibernate1;

import jakarta.persistence.*;

public class DriverCar {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("dev");

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        Engine e = new Engine();
        e.setId(203);
        e.setCc(1500);

        Car c = new Car();
        c.setId(104);
        c.setBrand("Honda");
        c.setEngine(e);   // assigning engine to car

        et.begin();
        em.persist(c);
        em.persist(e);
        et.commit();
    }
}
