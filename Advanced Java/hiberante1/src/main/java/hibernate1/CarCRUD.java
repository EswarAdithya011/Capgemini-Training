package hibernate1;

import jakarta.persistence.*;

public class CarCRUD {

    EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("dev");
    EntityManager em = emf.createEntityManager();
    EntityTransaction et = em.getTransaction();

    // ----------------- INSERT -----------------
    public void saveCar(Car c, Engine e) {

        et.begin();
        em.persist(e);
        em.persist(c);
        et.commit();
    }

    // ----------------- UPDATE Car brand -----------------
    public void updateCarBrand(int carId, String newBrand) {

        et.begin();
        Car c = em.find(Car.class, carId);

        if (c != null) {
            c.setBrand(newBrand);
        }

        et.commit();
    }

    // ----------------- UPDATE Engine cc -----------------
    public void updateEngineCC(int engineId, int newCC) {

        et.begin();
        Engine e = em.find(Engine.class, engineId);

        if (e != null) {
            e.setCc(newCC);
        }

        et.commit();
    }

    // ----------------- FIND -----------------
    public void findCar(int carId) {

        Car c = em.find(Car.class, carId);

        if (c != null) {
            System.out.println(c.getId());
            System.out.println(c.getBrand());
            System.out.println(c.getEngine().getCc());
        }
    }

    // ----------------- DELETE -----------------
    public void deleteCar(int carId) {

        et.begin();

        Car c = em.find(Car.class, carId);

        if (c != null) {
            Engine e = c.getEngine();

            em.remove(c);     // remove car
            em.remove(e);     // remove engine
        }

        et.commit();
    }
}