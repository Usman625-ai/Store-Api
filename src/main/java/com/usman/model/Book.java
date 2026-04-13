package com.usman.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    @Size(min = 1, max = 200, message = "Title must be between 1 and 200 characters")
    @Column(nullable = false)
    private String title;

    @NotBlank(message = "Author is required")
    @Size(min = 1, max = 100, message = "Author name must be between 1 and 100 characters")
    @Column(nullable = false)
    private String author;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be greater than 0")
    @Column(nullable = false)
    private Double price;

    @NotBlank(message = "ISBN is required")
    @Pattern(regexp = "^[0-9]{10}|[0-9]{13}$", message = "ISBN must be 10 or 13 digits")
    @Column(unique = true, nullable = false)
    private String isbn;

    @NotNull(message = "Published date is required")
    @PastOrPresent(message = "Published date cannot be in the future")
    @Column(name = "published_date", nullable = false)
    private LocalDate publishedDate;

    // JDK 21: Using record for DTO (Data Transfer Object)
    public record BookDTO(
            String title,
            String author,
            Double price,
            String isbn,
            LocalDate publishedDate
    ) {}

    // Constructors
    public Book() {}

    public Book(String title, String author, Double price, String isbn, LocalDate publishedDate) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.isbn = isbn;
        this.publishedDate = publishedDate;
    }

    // Factory method using record (JDK 21 feature)
    public static Book fromDTO(BookDTO dto) {
        return new Book(
                dto.title(),
                dto.author(),
                dto.price(),
                dto.isbn(),
                dto.publishedDate()
        );
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public LocalDate getPublishedDate() { return publishedDate; }
    public void setPublishedDate(LocalDate publishedDate) { this.publishedDate = publishedDate; }

    // Optional: Using text blocks (JDK 15+, enhanced in JDK 21)
    @Override
    public String toString() {
        return """
            Book {
                id: %d
                title: '%s'
                author: '%s'
                price: $%.2f
                isbn: '%s'
                publishedDate: %s
            }
            """.formatted(id, title, author, price, isbn, publishedDate);
    }
}
