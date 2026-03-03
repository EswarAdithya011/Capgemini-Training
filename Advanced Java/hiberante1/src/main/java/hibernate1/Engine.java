package hibernate1;

import jakarta.persistence.*;

@Entity
public class Engine {

    @Id
    private int id;

    private int cc;

    // getters & setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCc() {
        return cc;
    }

    public void setCc(int cc) {
        this.cc = cc;
    }
}