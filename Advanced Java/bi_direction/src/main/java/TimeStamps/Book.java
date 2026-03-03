package TimeStamps;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.*;

@Entity
@Table(name = "book_table")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "book_name", unique = true, nullable = false, length = 100)
    private String name;

    @Column(updatable = false, nullable = false)
    private String author;

    @Column(nullable = false)
    private double price;

    @Column(name = "publish_date")
    private LocalDate publishDate;

    @Enumerated(EnumType.STRING)
    private BookType type;   // ENUM example

    @Lob
    private String description;   // long text field

    @Version
    private int version;   // optimistic locking

    @Transient
    private String tempNote;   // NOT stored in DB

    @CreationTimestamp
    private LocalDateTime created_dataTime;

    @UpdateTimestamp
    private LocalDateTime updated_dateTime;

    // ===== Lifecycle Callback =====
    @PrePersist
    public void beforeSave() {
        System.out.println("Book is about to be saved...");
    }

    // ===== Getters & Setters =====

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public LocalDate getPublishDate() { return publishDate; }
    public void setPublishDate(LocalDate publishDate) { this.publishDate = publishDate; }

    public BookType getType() { return type; }
    public void setType(BookType type) { this.type = type; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getCreated_dataTime() { return created_dataTime; }
    public LocalDateTime getUpdated_dateTime() { return updated_dateTime; }
}
