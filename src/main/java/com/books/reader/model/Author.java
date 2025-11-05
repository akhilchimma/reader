package com.books.reader.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Author {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public long authorId;
    public String name;
    public String dateOfBirth; 
    public String nationality;
    public Author() {}

    public long getAuthorId(){
        return authorId;
    }
    public String getName(){
        return name;
    }
    public String getDateOfBirth(){
        return dateOfBirth;
    }
    public String getNationality(){
        return nationality;
    }
    public void setAuthorId(long authorId){
        this.authorId = authorId;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setDateOfBirth(String dateOfBirth){
        this.dateOfBirth = dateOfBirth;
    }
    public void setNationality(String nationality){
        this.nationality = nationality;
    }
}
