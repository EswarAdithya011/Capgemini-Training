package OneToMany;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Bank {

    @Id
    private int id;

    private String name;
    private String location;

    @OneToMany
   // @JoinColumn(name = "bank_id")   // FK in Account table
    private List<Account> accounts;

    	
    public Bank() {
		super();
		// TODO Auto-generated constructor stub
	}
	// getters & setters
    public int getId() { 
    	return id; 
    }
    public void setId(int id) { 
    		this.id = id; 
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public List<Account> getAccounts() { return accounts; }
    public void setAccounts(List<Account> accounts) { this.accounts = accounts; }
}