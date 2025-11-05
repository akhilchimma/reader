package com.books.reader.controller;

import com.books.reader.model.Book;
import com.books.reader.service.BookService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;





@RestController
@RequestMapping("/api/books")
public class BookController {
    @Autowired private BookService bookService;

    @GetMapping("/")
    public List<Book> getAllBooks() {
        return bookService.findAllBooks();
    }
    @PostMapping("/")
    public Book addBook(@RequestBody Book book) {
        return bookService.addBook(book);
    }

    @GetMapping("/{id}")
    public Book getBookbyId(@PathVariable String id) {
        return bookService.getBookById(Long.parseLong(id));
    }
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable String id, @RequestBody Book updatedBook) {
        return bookService.updateBook(Long.parseLong(id), updatedBook);        
    }
    @DeleteMapping("/{id}")
    public String deleteBookbyId(@PathVariable String id) {
        return bookService.deleteBookById(Long.parseLong(id));
    }
    
    
}
