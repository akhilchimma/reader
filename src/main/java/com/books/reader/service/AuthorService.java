package com.books.reader.service;

import com.books.reader.model.Author;
import com.books.reader.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {
    @Autowired private AuthorRepository authorRepository;

    public Author addAuthor(Author author) {
        return authorRepository.save(author);
    }
    public Author getAuthorById(long id) {
        return authorRepository.findById(id).orElse(null);
    }
    public List<Author> findAuthorByName(String name) {
        return authorRepository.findByNameIgnoreCase(name);
    }
    public List<Author> findAuthorByNationality(String nationality) {
        return authorRepository.findByNationality(nationality);
    }
    public List<Author> findAllAuthors() {
        return authorRepository.findAll();
    }
    public String deleteAuthorById(long id) {
        authorRepository.deleteById(id);
        return "Author with id " + id + " deleted.";
    }
    public Author updateAuthor(long id, Author updatedAuthor) {
        return authorRepository.findById(id)
            .map(existingAuthor -> {
                existingAuthor.setName(updatedAuthor.getName());
                existingAuthor.setNationality(updatedAuthor.getNationality());
                return authorRepository.save(existingAuthor);
            })
            .orElse(null);
    }
}
