package ECommerce;

import jakarta.persistence.*;
import java.util.*;

public class EcommerceDriver {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("dev");

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        Categories cat = new Categories();
        cat.setCategory_ID(1);
        cat.setCategory_name("Electronics");
        cat.setCategory_type("Digital");

        Products p1 = new Products();
        p1.setProduct_ID(10);
        p1.setProduct_name("Laptop");
        p1.setCategories(cat);

        Products p2 = new Products();
        p2.setProduct_ID(11);
        p2.setProduct_name("Mobile");
        p2.setCategories(cat);

        Customer cust = new Customer();
        cust.setCustomer_ID(100);
        cust.setName("Eswar");
        cust.setEmail("mail@gmail.com");
        cust.setAddress("India");

        Delivery del = new Delivery();
        del.setDelivery_ID(500);
        del.setType("Express");
        del.setStatus("Shipped");

        Orders order = new Orders();
        order.setOrder_ID(1000);
        order.setOrder_date("12-02-2026");
        order.setCustomer(cust);
        order.setDelivery(del);

        List<Products> plist = new ArrayList<>();
        plist.add(p1);
        plist.add(p2);
        order.setProducts(plist);

        et.begin();
        em.persist(cat);
        em.persist(p1);
        em.persist(p2);
        em.persist(cust);
        em.persist(del);
        em.persist(order);
        et.commit();

        System.out.println("Saved Successfully");

        em.close();
        emf.close();
    }
}
