package ECommerce;

import java.util.List;
import jakarta.persistence.*;

@Entity
public class Orders {

    @Id
    private int Order_ID;
    private String Order_date;

    @ManyToOne
    @JoinColumn(name="Customer_ID")
    private Customer customer;

    @ManyToMany
    @JoinTable(
        name="orders_products",
        joinColumns=@JoinColumn(name="Order_ID"),
        inverseJoinColumns=@JoinColumn(name="Product_ID")
    )
    private List<Products> products;

    @ManyToOne
    @JoinColumn(name="Delivery_ID")
    private Delivery delivery;

    public int getOrder_ID() { return Order_ID; }
    public void setOrder_ID(int order_ID) { Order_ID = order_ID; }

    public String getOrder_date() { return Order_date; }
    public void setOrder_date(String order_date) { Order_date = order_date; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public List<Products> getProducts() { return products; }
    public void setProducts(List<Products> products) { this.products = products; }

    public Delivery getDelivery() { return delivery; }
    public void setDelivery(Delivery delivery) { this.delivery = delivery; }
}
