package com.student.erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.erp.model.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
}
