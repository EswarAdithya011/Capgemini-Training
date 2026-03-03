package ManyToOne;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class FindEmployeeCompany {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("dev");

        EntityManager em = emf.createEntityManager();

        // Fetch Employee with ID = 10
        Employee1 emp = em.find(Employee1.class, 10);

            System.out.println("----- Employee Details -----");
            System.out.println(emp.getId());
            System.out.println(emp.getName());
            System.out.println(emp.getSal());

            // Fetch company from employee
            Company comp = emp.getCompany();

            System.out.println("----- Company Details -----");
            System.out.println(comp.getId());
            System.out.println(comp.getName());
            System.out.println(comp.getLoc());
    }
}
