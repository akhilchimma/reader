package com.books.reader.controller;

import com.books.reader.model.Author;
import com.books.reader.service.AuthorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;


import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;


@RestController
@RequestMapping("/api/author")
public class AuthorController {
    @Autowired private AuthorService authorService;

    @GetMapping("")
    public List<Author> getAllAuthors() {
        return authorService.findAllAuthors();
    }

    @PostMapping("")
    public Author addAuthor(@RequestBody Author author) {
        return authorService.addAuthor(author);
    }

    @GetMapping("/find")
    public ResponseEntity<?> getAuthor(@RequestParam(required = false) Long id,
                        @RequestParam(required = false) String name) {
        if (id != null){
            Author author = authorService.getAuthorById(id);
            return author != null ? ResponseEntity.ok(author) : ResponseEntity.notFound().build();
        }
        if (name != null){
            List<Author> authors = authorService.findAuthorByName(name);
            if (authors.isEmpty()){
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(authors);
        }
        throw new IllegalArgumentException("Please provide either 'id' or 'name'.");
    }

    @DeleteMapping("/{id}")
    public String deleteAuthorById(@PathVariable String id) {
        return authorService.deleteAuthorById(Long.parseLong(id));
    }

    @PutMapping("/{id}")
    public Author putMethodName(@PathVariable String id, @RequestBody Author updatedAuthor) {
        return authorService.updateAuthor(Long.parseLong(id), updatedAuthor);
    }
}
