package com.books.reader.service;
import com.books.reader.repository.BookRepository;
import com.books.reader.model.Book;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    @Autowired private BookRepository bookRepository;

    public List<Book> findAllBooks() {
        return bookRepository.findAll();
    }

    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    public Book getBookById(long id) {
        return bookRepository.findById(id).orElse(null);
    }

    public Book updateBook(long id, Book updatedBook) {
        return bookRepository.findById(id)
            .map(existingBook -> {
                BeanUtils.copyProperties(updatedBook, existingBook, "bookId");
                return bookRepository.save(existingBook);
            })
            .orElse(null);
    }

    public String deleteBookById(long id) {
        bookRepository.deleteById(id);
        return "Book with id " + id + " deleted.";
    }
}
