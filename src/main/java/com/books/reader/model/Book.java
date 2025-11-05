package com.books.reader.model;

import jakarta.persistence.Id;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class Book {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public long bookId;
    public String name;
    public String author;

    public Book() {}

    public long getBookId(){
        return bookId;
    }
    public String getName(){
        return name;
    }
    public String getAuthor(){
        return author;
    }
    public void setBookId(long bookId){
        this.bookId = bookId;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setAuthor(String author){
        this.author = author;
    }
}
