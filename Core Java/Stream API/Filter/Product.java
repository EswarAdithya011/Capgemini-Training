package StreamApi.Filter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;

public class Product {
	int id;
	String name;
	double price;

	Product(int id,String name,double price)
	{
		this.id=id;
		this.name=name;
		this.price=price;
	}
	public static void main(String[] args) {
List<Product> productList = new ArrayList();
productList.add(new Product(1,"HP Laptop",25000));
productList.add(new Product(2,"Dell Laptop",50000));
productList.add(new Product(3,"Sony Laptop",30000));
productList.add(new Product(4,"Lenovo Laptop",45000));
productList.add(new Product(5,"Apple Laptop",50000));
	
productList.stream()
					.filter(p->p.price >30000)
					.forEach(pr->System.out.println(pr.price));
	}
}
