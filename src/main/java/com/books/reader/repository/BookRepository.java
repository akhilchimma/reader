package com.books.reader.repository;

import com.books.reader.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
    public Book findByName(String name);
    public Book findByAuthor(String author);
}
