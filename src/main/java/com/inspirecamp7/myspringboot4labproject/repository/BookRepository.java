package com.inspirecamp7.myspringboot4labproject.repository;

import com.inspirecamp7.myspringboot4labproject.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    public Optional<Book> findByIsbn(String isbn);
    public List<Book> findByAuthor(String author);
}