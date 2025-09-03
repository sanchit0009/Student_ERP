package com.student.erp.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "library_record")
public class LibraryRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate issuedDate;
    private LocalDate returnDate;

    @ManyToOne
    @JoinColumn(name = "book_id", referencedColumnName = "id") // FK → library_book.id
    private LibraryBook book;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id") // FK → users.id
    private User user;

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getIssuedDate() { return issuedDate; }
    public void setIssuedDate(LocalDate issuedDate) { this.issuedDate = issuedDate; }

    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    public LibraryBook getBook() { return book; }
    public void setBook(LibraryBook book) { this.book = book; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
