package ECommerce;

import java.util.List;
import jakarta.persistence.*;

@Entity
public class Products {

    @Id
    private int Product_ID;
    private String Product_name;

    @ManyToOne
    @JoinColumn(name="Category_ID")
    private Categories categories;

    @ManyToMany(mappedBy = "products")
    private List<Orders> orders;

    public int getProduct_ID() { return Product_ID; }
    public void setProduct_ID(int product_ID) { Product_ID = product_ID; }

    public String getProduct_name() { return Product_name; }
    public void setProduct_name(String product_name) { Product_name = product_name; }

    public Categories getCategories() { return categories; }
    public void setCategories(Categories categories) { this.categories = categories; }

    public List<Orders> getOrders() { return orders; }
    public void setOrders(List<Orders> orders) { this.orders = orders; }
}
