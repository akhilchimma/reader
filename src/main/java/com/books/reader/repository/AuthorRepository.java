package com.books.reader.repository;

import com.books.reader.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    public List<Author> findByName(String name);
    public List<Author> findByNationality(String nationality);
    public List<Author> findByNameIgnoreCase(String name);
}
