package ECommerce;

import java.util.List;
import jakarta.persistence.*;

@Entity
public class Delivery {

    @Id
    private int Delivery_ID;
    private String Type;
    private String Status;

    @OneToMany(mappedBy = "delivery")
    private List<Orders> orders;

    public int getDelivery_ID() { return Delivery_ID; }
    public void setDelivery_ID(int delivery_ID) { Delivery_ID = delivery_ID; }

    public String getType() { return Type; }
    public void setType(String type) { Type = type; }

    public String getStatus() { return Status; }
    public void setStatus(String status) { Status = status; }

    public List<Orders> getOrders() { return orders; }
    public void setOrders(List<Orders> orders) { this.orders = orders; }
}
