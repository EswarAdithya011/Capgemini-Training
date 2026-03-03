package ECommerce;

import java.util.List;
import jakarta.persistence.*;

@Entity
public class Customer {

    @Id
    private int Customer_ID;
    private String name;
    private String Email;
    private String address;

    @OneToMany(mappedBy = "customer")
    private List<Orders> orders;

    public int getCustomer_ID() { return Customer_ID; }
    public void setCustomer_ID(int customer_ID) { Customer_ID = customer_ID; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return Email; }
    public void setEmail(String email) { Email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public List<Orders> getOrders() { return orders; }
    public void setOrders(List<Orders> orders) { this.orders = orders; }
}
