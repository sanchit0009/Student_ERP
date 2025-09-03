package com.student.erp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "performance")
public class Performance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String subject;
    private int marks;

    @ManyToOne
    @JoinColumn(name = "student_id", referencedColumnName = "id") // FK → users.id
    private User student;

    public Performance() {}

    public Performance(String subject, int marks, User student) {
        this.subject = subject;
        this.marks = marks;
        this.student = student;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public int getMarks() { return marks; }
    public void setMarks(int marks) { this.marks = marks; }

    public User getStudent() { return student; }
    public void setStudent(User student) { this.student = student; }
}
